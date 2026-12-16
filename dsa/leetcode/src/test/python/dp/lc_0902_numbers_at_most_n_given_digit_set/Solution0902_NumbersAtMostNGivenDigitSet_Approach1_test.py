import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0902_numbers_at_most_n_given_digit_set/python'))

import pytest

from Solution0902_NumbersAtMostNGivenDigitSet_Approach1 import Solution0902_NumbersAtMostNGivenDigitSet_Approach1


def test_example1():
    assert Solution0902_NumbersAtMostNGivenDigitSet_Approach1().atMostNGivenDigitSet(['1', '3', '5', '7'], 100) == 20


def test_example2():
    assert Solution0902_NumbersAtMostNGivenDigitSet_Approach1().atMostNGivenDigitSet(['1', '4', '9'], 1000000000) == 29523


def test_example3():
    assert Solution0902_NumbersAtMostNGivenDigitSet_Approach1().atMostNGivenDigitSet(['7'], 8) == 1
