import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1796_second_largest_digit_in_a_string/python'))

import pytest

from Solution1796_SecondLargestDigitInAString import Solution1796_SecondLargestDigitInAString


def test_example1():
    assert Solution1796_SecondLargestDigitInAString().secondHighest('dfa12321afd') == 2


def test_example2():
    assert Solution1796_SecondLargestDigitInAString().secondHighest('abc1111') == -1
