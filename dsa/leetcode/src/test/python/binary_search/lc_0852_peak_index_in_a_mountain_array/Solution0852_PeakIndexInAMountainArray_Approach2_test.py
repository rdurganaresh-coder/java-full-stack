import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0852_peak_index_in_a_mountain_array/python'))

import pytest

from Solution0852_PeakIndexInAMountainArray_Approach2 import Solution0852_PeakIndexInAMountainArray_Approach2


def test_example1():
    assert Solution0852_PeakIndexInAMountainArray_Approach2().peakIndexInMountainArray([0, 1, 0]) == 1


def test_example2():
    assert Solution0852_PeakIndexInAMountainArray_Approach2().peakIndexInMountainArray([0, 2, 1, 0]) == 1


def test_example3():
    assert Solution0852_PeakIndexInAMountainArray_Approach2().peakIndexInMountainArray([0, 10, 5, 2]) == 1
