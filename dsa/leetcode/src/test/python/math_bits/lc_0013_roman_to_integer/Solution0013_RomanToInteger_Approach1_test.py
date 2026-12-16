import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0013_roman_to_integer/python'))

import pytest

from Solution0013_RomanToInteger_Approach1 import Solution0013_RomanToInteger_Approach1


def test_example1():
    assert Solution0013_RomanToInteger_Approach1().romanToInt('III') == 3


def test_example2():
    assert Solution0013_RomanToInteger_Approach1().romanToInt('LVIII') == 58


def test_example3():
    assert Solution0013_RomanToInteger_Approach1().romanToInt('MCMXCIV') == 1994
