#!/usr/bin/env python3
"""Build a deterministic *test fixture* from the exact E27 stock JAR.

Use on the reference build only. The fixture is not a release candidate.
This offline edit touches only the gameplay RNG initializer in h.class.
"""
import argparse
from hashlib import sha256
from pathlib import Path
from zipfile import ZipFile

STOCK = "74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646"
H = "74336da6fa21238379fdd1856f9723635c044f1d086c54a44ae16c972153872a"
OFFSET = 666
EXPECTED = bytes.fromhex("64bc0bb30010b80018401a8400ff9e0010b200101a")


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("stock", type=Path, help="extracted, unmodified stock JAR")
    parser.add_argument("fixture", type=Path, help="new, separate test-only output JAR")
    args = parser.parse_args()
    if sha256(args.stock.read_bytes()).hexdigest() != STOCK:
        parser.error("unrecognized stock SHA-256")
    with ZipFile(args.stock) as src:
        original = src.read("h.class")
        if sha256(original).hexdigest() != H or original[OFFSET-6:OFFSET+15] != EXPECTED:
            parser.error("unrecognized RNG initializer")
        # invokestatic System.currentTimeMillis:()J -> lconst_1; nop; nop.
        # Same byte length and stack effect; no instruction/StackMap offsets move.
        seeded = original[:OFFSET] + bytes.fromhex("0a0000") + original[OFFSET+3:]
        with args.fixture.open("xb") as out:
            with ZipFile(out, "w") as dst:
                dst.comment = src.comment
                for info in src.infolist():
                    dst.writestr(info, seeded if info.filename == "h.class" else src.read(info))
    print("Test fixture SHA-256:", sha256(args.fixture.read_bytes()).hexdigest())


if __name__ == "__main__":
    main()
