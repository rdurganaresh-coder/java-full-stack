import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0275_h_index_ii/python'))

import pytest

from Solution0275_HIndexIi import Solution0275_HIndexIi


def test_example1():
    assert Solution0275_HIndexIi().hIndex([0, 1, 3, 5, 6]) == 3


def test_example2():
    assert Solution0275_HIndexIi().hIndex([1, 2, 100]) == 2
