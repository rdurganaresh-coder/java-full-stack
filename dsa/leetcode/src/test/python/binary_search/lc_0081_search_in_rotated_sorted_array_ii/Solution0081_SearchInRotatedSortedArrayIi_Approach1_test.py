import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0081_search_in_rotated_sorted_array_ii/python'))

import pytest

from Solution0081_SearchInRotatedSortedArrayIi_Approach1 import Solution0081_SearchInRotatedSortedArrayIi_Approach1


def test_example1():
    assert Solution0081_SearchInRotatedSortedArrayIi_Approach1().search([2, 5, 6, 0, 0, 1, 2], 0) == True


def test_example2():
    assert Solution0081_SearchInRotatedSortedArrayIi_Approach1().search([2, 5, 6, 0, 0, 1, 2], 3) == False
