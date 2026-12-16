import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1979_find_greatest_common_divisor_of_array/python'))

import pytest

from Solution1979_FindGreatestCommonDivisorOfArray_Approach2 import Solution1979_FindGreatestCommonDivisorOfArray_Approach2


def test_example1():
    assert Solution1979_FindGreatestCommonDivisorOfArray_Approach2().findGCD([2, 5, 6, 9, 10]) == 2


def test_example2():
    assert Solution1979_FindGreatestCommonDivisorOfArray_Approach2().findGCD([7, 5, 6, 8, 3]) == 1


def test_example3():
    assert Solution1979_FindGreatestCommonDivisorOfArray_Approach2().findGCD([3, 3]) == 3
