import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1015_smallest_integer_divisible_by_k/python'))

import pytest

from Solution1015_SmallestIntegerDivisibleByK_Approach3 import Solution1015_SmallestIntegerDivisibleByK_Approach3


def test_example1():
    assert Solution1015_SmallestIntegerDivisibleByK_Approach3().smallestRepunitDivByK(1) == 1


def test_example2():
    assert Solution1015_SmallestIntegerDivisibleByK_Approach3().smallestRepunitDivByK(2) == -1


def test_example3():
    assert Solution1015_SmallestIntegerDivisibleByK_Approach3().smallestRepunitDivByK(3) == 3
