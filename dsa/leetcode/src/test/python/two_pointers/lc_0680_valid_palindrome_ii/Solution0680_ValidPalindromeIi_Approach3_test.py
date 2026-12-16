import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0680_valid_palindrome_ii/python'))

import pytest

from Solution0680_ValidPalindromeIi_Approach3 import Solution0680_ValidPalindromeIi_Approach3


def test_example1():
    assert Solution0680_ValidPalindromeIi_Approach3().validPalindrome('aba') == True


def test_example2():
    assert Solution0680_ValidPalindromeIi_Approach3().validPalindrome('abca') == True


def test_example3():
    assert Solution0680_ValidPalindromeIi_Approach3().validPalindrome('abc') == False
