import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0564_find_the_closest_palindrome/python'))

import pytest

from Solution0564_FindTheClosestPalindrome_Approach1 import Solution0564_FindTheClosestPalindrome_Approach1


def test_example1():
    assert Solution0564_FindTheClosestPalindrome_Approach1().nearestPalindromic('123') == '121'


def test_example2():
    assert Solution0564_FindTheClosestPalindrome_Approach1().nearestPalindromic('1') == '0'
