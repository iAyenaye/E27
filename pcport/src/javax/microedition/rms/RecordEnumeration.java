package javax.microedition.rms;

public interface RecordEnumeration {
    int numRecords();
    byte[] nextRecord() throws RecordStoreException, InvalidRecordIDException;
    int nextRecordId();
    byte[] previousRecord() throws RecordStoreException, InvalidRecordIDException;
    int previousRecordId();
    boolean hasNextElement();
    boolean hasPreviousElement();
    void reset();
    void rebuild();
    void keepUpdated(boolean keepUpdated);
    boolean isKeptUpdated();
    void destroy();
}
