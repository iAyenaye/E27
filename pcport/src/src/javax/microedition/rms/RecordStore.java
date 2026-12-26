package javax.microedition.rms;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * PC port RecordStore. Each record store is one file under the "rms" directory
 * next to the working directory (override with -De27.rms.dir=...).
 * File format: magic int, version int, record count int, then records:
 * int id, int length, bytes.
 */
public class RecordStore {

    public static final int AUTHMODE_PRIVATE = 0;
    public static final int AUTHMODE_ANY = 1;

    private static final Map<String, RecordStore> OPEN = new HashMap<>();

    private final File file;
    private final String name;
    private final LinkedHashMap<Integer, byte[]> records = new LinkedHashMap<>();
    private int nextId = 1;
    private int version = 1;
    private final List<RecordListener> listeners = new ArrayList<>();

    private RecordStore(String name, File file) {
        this.name = name;
        this.file = file;
    }

    private static File storeFile(String recordStoreName) {
        if (recordStoreName == null || recordStoreName.length() > 32)
            throw new IllegalArgumentException("bad record store name");
        String dir = System.getProperty("e27.rms.dir", "rms");
        File d = new File(dir);
        if (!d.exists()) d.mkdirs();
        StringBuilder sb = new StringBuilder();
        for (char c : recordStoreName.toCharArray())
            sb.append(Character.isLetterOrDigit(c) || c == '-' || c == '_' ? c : '_');
        return new File(d, sb.toString() + ".rs");
    }

    public static void deleteRecordStore(String recordStoreName)
            throws RecordStoreException, RecordStoreNotFoundException {
        File f = storeFile(recordStoreName);
        if (OPEN.containsKey(recordStoreName))
            throw new RecordStoreException("record store is open: " + recordStoreName);
        if (!f.exists()) throw new RecordStoreNotFoundException(recordStoreName);
        if (!f.delete()) throw new RecordStoreException("cannot delete " + recordStoreName);
    }

    public static RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary)
            throws RecordStoreException, RecordStoreFullException, RecordStoreNotFoundException {
        RecordStore existing = OPEN.get(recordStoreName);
        if (existing != null) return existing;
        File f = storeFile(recordStoreName);
        if (!f.exists()) {
            if (!createIfNecessary) throw new RecordStoreNotFoundException(recordStoreName);
            RecordStore rs = new RecordStore(recordStoreName, f);
            rs.save();
            OPEN.put(recordStoreName, rs);
            return rs;
        }
        RecordStore rs = new RecordStore(recordStoreName, f);
        try (DataInputStream in = new DataInputStream(new FileInputStream(f))) {
            int magic = in.readInt();
            if (magic != 0x45325253) throw new IOException("bad magic");
            in.readInt(); // version
            int count = in.readInt();
            for (int i = 0; i < count; i++) {
                int id = in.readInt();
                int len = in.readInt();
                byte[] data = new byte[len];
                in.readFully(data);
                rs.records.put(id, data);
                if (id >= rs.nextId) rs.nextId = id + 1;
            }
        } catch (IOException e) {
            throw new RecordStoreException("cannot load " + recordStoreName + ": " + e);
        }
        OPEN.put(recordStoreName, rs);
        return rs;
    }

    public static RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary,
                                              int authmode, boolean writable)
            throws RecordStoreException, RecordStoreFullException, RecordStoreNotFoundException {
        return openRecordStore(recordStoreName, createIfNecessary);
    }

    public static RecordStore openRecordStore(String recordStoreName, String vendorName, String suiteName)
            throws RecordStoreException, RecordStoreNotFoundException {
        return openRecordStore(recordStoreName, false);
    }

    public static String[] listRecordStores() {
        String dir = System.getProperty("e27.rms.dir", "rms");
        File d = new File(dir);
        String[] names = d.list((folder, n) -> n.endsWith(".rs"));
        if (names == null) return null;
        for (int i = 0; i < names.length; i++)
            names[i] = names[i].substring(0, names[i].length() - 3);
        return names;
    }

    private void requireOpen() throws RecordStoreNotOpenException {
        if (!OPEN.containsKey(name)) throw new RecordStoreNotOpenException();
    }

    public void closeRecordStore() throws RecordStoreNotOpenException, RecordStoreException {
        requireOpen();
        OPEN.remove(name);
        save();
    }

    public String getName() throws RecordStoreNotOpenException { requireOpen(); return name; }
    public int getVersion() throws RecordStoreNotOpenException { requireOpen(); return version; }

    public int getNumRecords() throws RecordStoreNotOpenException {
        requireOpen();
        return records.size();
    }

    public int getSize() throws RecordStoreNotOpenException {
        requireOpen();
        return (int) file.length();
    }

    public int getSizeAvailable() throws RecordStoreNotOpenException { return 64 * 1024 * 1024; }

    public long getLastModified() throws RecordStoreNotOpenException { return file.lastModified(); }

    public void setMode(int authmode, boolean writable) throws RecordStoreException {}

    public int getNextRecordID() throws RecordStoreNotOpenException, RecordStoreException {
        requireOpen();
        return nextId;
    }

    public int addRecord(byte[] data, int offset, int numBytes)
            throws RecordStoreNotOpenException, RecordStoreException, RecordStoreFullException {
        requireOpen();
        byte[] copy = new byte[numBytes];
        System.arraycopy(data, offset, copy, 0, numBytes);
        records.put(nextId, copy);
        version++;
        save();
        int id = nextId++;
        for (RecordListener l : listeners) l.recordAdded(this, id);
        return id;
    }

    public void deleteRecord(int recordId)
            throws RecordStoreNotOpenException, InvalidRecordIDException, RecordStoreException {
        requireOpen();
        if (records.remove(recordId) == null) throw new InvalidRecordIDException(String.valueOf(recordId));
        version++;
        save();
        for (RecordListener l : listeners) l.recordDeleted(this, recordId);
    }

    public int getRecordSize(int recordId)
            throws RecordStoreNotOpenException, InvalidRecordIDException, RecordStoreException {
        requireOpen();
        byte[] r = records.get(recordId);
        if (r == null) throw new InvalidRecordIDException(String.valueOf(recordId));
        return r.length;
    }

    public byte[] getRecord(int recordId)
            throws RecordStoreNotOpenException, InvalidRecordIDException, RecordStoreException {
        requireOpen();
        byte[] r = records.get(recordId);
        if (r == null) throw new InvalidRecordIDException(String.valueOf(recordId));
        return r.clone();
    }

    public int getRecord(int recordId, byte[] buffer, int offset)
            throws RecordStoreNotOpenException, InvalidRecordIDException, RecordStoreException {
        requireOpen();
        byte[] r = records.get(recordId);
        if (r == null) throw new InvalidRecordIDException(String.valueOf(recordId));
        if (offset + r.length > buffer.length) throw new ArrayIndexOutOfBoundsException();
        System.arraycopy(r, 0, buffer, offset, r.length);
        return r.length;
    }

    public void setRecord(int recordId, byte[] newData, int offset, int numBytes)
            throws RecordStoreNotOpenException, InvalidRecordIDException, RecordStoreException,
                   RecordStoreFullException {
        requireOpen();
        byte[] old = records.get(recordId);
        if (old == null) throw new InvalidRecordIDException(String.valueOf(recordId));
        byte[] copy = new byte[numBytes];
        System.arraycopy(newData, offset, copy, 0, numBytes);
        records.put(recordId, copy);
        version++;
        save();
        for (RecordListener l : listeners) l.recordChanged(this, recordId);
    }

    public RecordEnumeration enumerateRecords(RecordFilter filter, RecordComparator comparator,
                                              boolean keepUpdated)
            throws RecordStoreNotOpenException {
        requireOpen();
        List<byte[]> snapshot = new ArrayList<>();
        for (byte[] r : records.values()) {
            byte[] c = r.clone();
            if (filter == null || filter.matches(c)) snapshot.add(c);
        }
        if (comparator != null)
            snapshot.sort(comparator::compare);
        return new Enumeration(snapshot, filter != null || comparator != null, keepUpdated);
    }

    public void addRecordListener(RecordListener l) { if (l != null) listeners.add(l); }
    public void removeRecordListener(RecordListener l) { listeners.remove(l); }

    private synchronized void save() throws RecordStoreException {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(file))) {
            out.writeInt(0x45325253); // "E2RS"
            out.writeInt(1);
            out.writeInt(records.size());
            for (Map.Entry<Integer, byte[]> e : records.entrySet()) {
                out.writeInt(e.getKey());
                out.writeInt(e.getValue().length);
                out.write(e.getValue());
            }
        } catch (IOException e) {
            throw new RecordStoreException("cannot save " + name + ": " + e);
        }
    }

    private static final class Enumeration implements RecordEnumeration {
        private final List<byte[]> records;
        private final List<byte[]> base;
        private int index;
        private final boolean filtered;
        private final boolean keepUpdated;

        Enumeration(List<byte[]> records, boolean filtered, boolean keepUpdated) {
            this.records = records;
            this.base = records;
            this.filtered = filtered;
            this.keepUpdated = keepUpdated;
        }

        public int numRecords() { return records.size(); }
        public boolean hasNextElement() { return index < records.size(); }
        public boolean hasPreviousElement() { return index > 0; }
        public byte[] nextRecord() { return records.get(index++).clone(); }
        public int nextRecordId() { return index; }
        public byte[] previousRecord() { return records.get(--index).clone(); }
        public int previousRecordId() { return index - 1; }
        public void reset() { index = 0; }
        public void rebuild() {}
        public void keepUpdated(boolean k) {}
        public boolean isKeptUpdated() { return keepUpdated; }
        public void destroy() {}
    }
}
