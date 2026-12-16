import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1071_greatest_common_divisor_of_strings/python'))

import pytest

from Solution1071_GreatestCommonDivisorOfStrings_Approach2 import Solution1071_GreatestCommonDivisorOfStrings_Approach2


def test_example1():
    assert Solution1071_GreatestCommonDivisorOfStrings_Approach2().gcdOfStrings('ABCABC', 'ABC') == 'ABC'


def test_example2():
    assert Solution1071_GreatestCommonDivisorOfStrings_Approach2().gcdOfStrings('ABABAB', 'ABAB') == 'AB'


def test_example3():
    assert Solution1071_GreatestCommonDivisorOfStrings_Approach2().gcdOfStrings('LEET', 'CODE') == ''


def test_example4():
    assert Solution1071_GreatestCommonDivisorOfStrings_Approach2().gcdOfStrings('AAAAAB', 'AAA') == ''
