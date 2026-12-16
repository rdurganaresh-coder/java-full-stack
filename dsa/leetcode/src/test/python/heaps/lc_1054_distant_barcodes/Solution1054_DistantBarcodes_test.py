import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1054_distant_barcodes/python'))

import pytest

from Solution1054_DistantBarcodes import Solution1054_DistantBarcodes


def test_example1():
    assert Solution1054_DistantBarcodes().rearrangeBarcodes([1, 1, 1, 2, 2, 2]) == [2, 1, 2, 1, 2, 1]


def test_example2():
    assert Solution1054_DistantBarcodes().rearrangeBarcodes([1, 1, 1, 1, 2, 2, 3, 3]) == [1, 3, 1, 3, 1, 2, 1, 2]
