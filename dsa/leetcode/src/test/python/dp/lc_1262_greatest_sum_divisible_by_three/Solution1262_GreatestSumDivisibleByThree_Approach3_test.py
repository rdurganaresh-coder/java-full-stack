import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1262_greatest_sum_divisible_by_three/python'))

import pytest

from Solution1262_GreatestSumDivisibleByThree_Approach3 import Solution1262_GreatestSumDivisibleByThree_Approach3


def test_example1():
    assert Solution1262_GreatestSumDivisibleByThree_Approach3().maxSumDivThree([3, 6, 5, 1, 8]) == 18


def test_example2():
    assert Solution1262_GreatestSumDivisibleByThree_Approach3().maxSumDivThree([4]) == 0


def test_example3():
    assert Solution1262_GreatestSumDivisibleByThree_Approach3().maxSumDivThree([1, 2, 3, 4, 4]) == 12
