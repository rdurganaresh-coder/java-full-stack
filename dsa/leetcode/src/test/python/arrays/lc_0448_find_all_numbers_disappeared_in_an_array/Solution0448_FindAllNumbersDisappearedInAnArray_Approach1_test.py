import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0448_find_all_numbers_disappeared_in_an_array/python'))

import pytest

from Solution0448_FindAllNumbersDisappearedInAnArray_Approach1 import Solution0448_FindAllNumbersDisappearedInAnArray_Approach1


def test_example1():
    assert Solution0448_FindAllNumbersDisappearedInAnArray_Approach1().findDisappearedNumbers([4, 3, 2, 7, 8, 2, 3, 1]) == [5, 6]


def test_example2():
    assert Solution0448_FindAllNumbersDisappearedInAnArray_Approach1().findDisappearedNumbers([1, 1]) == [2]
