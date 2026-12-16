import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1901_find_a_peak_element_ii/python'))

import pytest

from Solution1901_FindAPeakElementIi_Approach2 import Solution1901_FindAPeakElementIi_Approach2


def test_example1():
    assert Solution1901_FindAPeakElementIi_Approach2().findPeakGrid([[1, 4], [3, 2]]) == [0, 1]


def test_example2():
    assert Solution1901_FindAPeakElementIi_Approach2().findPeakGrid([[10, 20, 15], [21, 30, 14], [7, 16, 32]]) == [1, 1]
