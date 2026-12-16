import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0357_count_numbers_with_unique_digits/python'))

import pytest

from Solution0357_CountNumbersWithUniqueDigits import Solution0357_CountNumbersWithUniqueDigits


def test_example1():
    assert Solution0357_CountNumbersWithUniqueDigits().countNumbersWithUniqueDigits(2) == 91


def test_example2():
    assert Solution0357_CountNumbersWithUniqueDigits().countNumbersWithUniqueDigits(0) == 1
