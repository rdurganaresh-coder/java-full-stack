import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3518_smallest_palindromic_rearrangement_ii/python'))

import pytest

from Solution3518_SmallestPalindromicRearrangementIi_Approach2 import Solution3518_SmallestPalindromicRearrangementIi_Approach2


def test_example1():
    assert Solution3518_SmallestPalindromicRearrangementIi_Approach2().smallestPalindrome('abba', 2) == 'baab'


def test_example2():
    assert Solution3518_SmallestPalindromicRearrangementIi_Approach2().smallestPalindrome('aa', 2) == ''


def test_example3():
    assert Solution3518_SmallestPalindromicRearrangementIi_Approach2().smallestPalindrome('bacab', 1) == 'abcba'
