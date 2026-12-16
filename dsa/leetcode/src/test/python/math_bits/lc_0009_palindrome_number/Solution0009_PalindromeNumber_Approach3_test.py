import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0009_palindrome_number/python'))

import pytest

from Solution0009_PalindromeNumber_Approach3 import Solution0009_PalindromeNumber_Approach3


def test_example1():
    assert Solution0009_PalindromeNumber_Approach3().isPalindrome(121) == True


def test_example2():
    assert Solution0009_PalindromeNumber_Approach3().isPalindrome(-121) == False


def test_example3():
    assert Solution0009_PalindromeNumber_Approach3().isPalindrome(10) == False
