import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2834_find_the_minimum_possible_sum_of_a_beautiful_array/python'))

import pytest

from Solution2834_FindTheMinimumPossibleSumOfABeautifulArray import Solution2834_FindTheMinimumPossibleSumOfABeautifulArray


def test_example1():
    assert Solution2834_FindTheMinimumPossibleSumOfABeautifulArray().minimumPossibleSum(2, 3) == 4


def test_example2():
    assert Solution2834_FindTheMinimumPossibleSumOfABeautifulArray().minimumPossibleSum(3, 3) == 8


def test_example3():
    assert Solution2834_FindTheMinimumPossibleSumOfABeautifulArray().minimumPossibleSum(1, 1) == 1
