import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0479_largest_palindrome_product/python'))

import pytest

from Solution0479_LargestPalindromeProduct import Solution0479_LargestPalindromeProduct


def test_example1():
    assert Solution0479_LargestPalindromeProduct().largestPalindrome(2) == 987


def test_example2():
    assert Solution0479_LargestPalindromeProduct().largestPalindrome(1) == 9
