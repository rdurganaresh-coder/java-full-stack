import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0034_find_first_and_last_position_of_element_in_sorted_array/python'))

import pytest

from Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2 import Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2


def test_example1():
    assert Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2().searchRange([5, 7, 7, 8, 8, 10], 8) == [3, 4]


def test_example2():
    assert Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2().searchRange([5, 7, 7, 8, 8, 10], 6) == [-1, -1]


def test_example3():
    assert Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2().searchRange([], 0) == [-1, -1]
