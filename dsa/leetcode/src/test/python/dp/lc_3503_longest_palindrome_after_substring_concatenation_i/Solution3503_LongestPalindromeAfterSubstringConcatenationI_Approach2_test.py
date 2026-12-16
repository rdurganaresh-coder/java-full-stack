import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3503_longest_palindrome_after_substring_concatenation_i/python'))

import pytest

from Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2 import Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2


def test_example1():
    assert Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2().longestPalindrome('a', 'a') == 2


def test_example2():
    assert Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2().longestPalindrome('abc', 'def') == 1


def test_example3():
    assert Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2().longestPalindrome('b', 'aaaa') == 4


def test_example4():
    assert Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2().longestPalindrome('abcde', 'ecdba') == 5
