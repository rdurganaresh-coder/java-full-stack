import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0153_find_minimum_in_rotated_sorted_array/python'))

import pytest

from Solution0153_FindMinimumInRotatedSortedArray_Approach1 import Solution0153_FindMinimumInRotatedSortedArray_Approach1


def test_example1():
    assert Solution0153_FindMinimumInRotatedSortedArray_Approach1().findMin([3, 4, 5, 1, 2]) == 1


def test_example2():
    assert Solution0153_FindMinimumInRotatedSortedArray_Approach1().findMin([4, 5, 6, 7, 0, 1, 2]) == 0


def test_example3():
    assert Solution0153_FindMinimumInRotatedSortedArray_Approach1().findMin([11, 13, 15, 17]) == 11
