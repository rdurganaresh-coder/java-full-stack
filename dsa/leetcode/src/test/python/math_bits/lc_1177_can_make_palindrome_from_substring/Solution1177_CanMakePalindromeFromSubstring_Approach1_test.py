import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1177_can_make_palindrome_from_substring/python'))

import pytest

from Solution1177_CanMakePalindromeFromSubstring_Approach1 import Solution1177_CanMakePalindromeFromSubstring_Approach1


def test_example1():
    assert Solution1177_CanMakePalindromeFromSubstring_Approach1().canMakePaliQueries('abcda', [[3, 3, 0], [1, 2, 0], [0, 3, 1], [0, 3, 2], [0, 4, 1]]) == [True, False, False, True, True]


def test_example2():
    assert Solution1177_CanMakePalindromeFromSubstring_Approach1().canMakePaliQueries('lyb', [[0, 1, 0], [2, 2, 1]]) == [False, True]
