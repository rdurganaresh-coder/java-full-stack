import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1287_element_appearing_more_than_25_in_sorted_array/python'))

import pytest

from Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1 import Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1


def test_example1():
    assert Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1().findSpecialInteger([1, 2, 2, 6, 6, 6, 6, 7, 10]) == 6


def test_example2():
    assert Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1().findSpecialInteger([1, 1]) == 1
