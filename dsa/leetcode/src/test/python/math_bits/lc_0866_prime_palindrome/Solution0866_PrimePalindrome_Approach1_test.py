import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0866_prime_palindrome/python'))

import pytest

from Solution0866_PrimePalindrome_Approach1 import Solution0866_PrimePalindrome_Approach1


def test_example1():
    assert Solution0866_PrimePalindrome_Approach1().primePalindrome(6) == 7


def test_example2():
    assert Solution0866_PrimePalindrome_Approach1().primePalindrome(8) == 11


def test_example3():
    assert Solution0866_PrimePalindrome_Approach1().primePalindrome(13) == 101
