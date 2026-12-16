import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0162_find_peak_element/python'))

import pytest

from Solution0162_FindPeakElement_Approach2 import Solution0162_FindPeakElement_Approach2


def test_example1():
    assert Solution0162_FindPeakElement_Approach2().findPeakElement([1, 2, 3, 1]) == 2


def test_example2():
    assert Solution0162_FindPeakElement_Approach2().findPeakElement([1, 2, 1, 3, 5, 6, 4]) == 5
