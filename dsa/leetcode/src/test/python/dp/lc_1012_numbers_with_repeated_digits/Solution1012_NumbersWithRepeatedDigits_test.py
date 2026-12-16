import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1012_numbers_with_repeated_digits/python'))

import pytest

from Solution1012_NumbersWithRepeatedDigits import Solution1012_NumbersWithRepeatedDigits


def test_example1():
    assert Solution1012_NumbersWithRepeatedDigits().numDupDigitsAtMostN(20) == 1


def test_example2():
    assert Solution1012_NumbersWithRepeatedDigits().numDupDigitsAtMostN(100) == 10


def test_example3():
    assert Solution1012_NumbersWithRepeatedDigits().numDupDigitsAtMostN(1000) == 262
