import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0154_find_minimum_in_rotated_sorted_array_ii/python'))

import pytest

from Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1 import Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1


def test_example1():
    assert Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1().findMin([1, 3, 5]) == 1


def test_example2():
    assert Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1().findMin([2, 2, 2, 0, 1]) == 0
