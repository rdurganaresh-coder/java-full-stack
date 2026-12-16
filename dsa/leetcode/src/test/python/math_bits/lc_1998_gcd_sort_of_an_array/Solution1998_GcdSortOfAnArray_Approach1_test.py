import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1998_gcd_sort_of_an_array/python'))

import pytest

from Solution1998_GcdSortOfAnArray_Approach1 import Solution1998_GcdSortOfAnArray_Approach1


def test_example1():
    assert Solution1998_GcdSortOfAnArray_Approach1().gcdSort([7, 21, 3]) == True


def test_example2():
    assert Solution1998_GcdSortOfAnArray_Approach1().gcdSort([5, 2, 6, 2]) == False


def test_example3():
    assert Solution1998_GcdSortOfAnArray_Approach1().gcdSort([10, 5, 9, 3, 15]) == True
