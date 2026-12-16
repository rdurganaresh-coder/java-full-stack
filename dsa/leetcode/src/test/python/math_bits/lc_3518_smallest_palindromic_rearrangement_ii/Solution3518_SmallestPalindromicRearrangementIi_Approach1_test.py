import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3518_smallest_palindromic_rearrangement_ii/python'))

import pytest

from Solution3518_SmallestPalindromicRearrangementIi_Approach1 import Solution3518_SmallestPalindromicRearrangementIi_Approach1


def test_example1():
    assert Solution3518_SmallestPalindromicRearrangementIi_Approach1().smallestPalindrome('abba', 2) == 'baab'


def test_example2():
    assert Solution3518_SmallestPalindromicRearrangementIi_Approach1().smallestPalindrome('aa', 2) == ''


def test_example3():
    assert Solution3518_SmallestPalindromicRearrangementIi_Approach1().smallestPalindrome('bacab', 1) == 'abcba'
