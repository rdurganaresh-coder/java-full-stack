import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0033_search_in_rotated_sorted_array/python'))

import pytest

from Solution0033_SearchInRotatedSortedArray_Approach2 import Solution0033_SearchInRotatedSortedArray_Approach2


def test_example1():
    assert Solution0033_SearchInRotatedSortedArray_Approach2().search([4, 5, 6, 7, 0, 1, 2], 0) == 4


def test_example2():
    assert Solution0033_SearchInRotatedSortedArray_Approach2().search([4, 5, 6, 7, 0, 1, 2], 3) == -1


def test_example3():
    assert Solution0033_SearchInRotatedSortedArray_Approach2().search([1], 0) == -1
