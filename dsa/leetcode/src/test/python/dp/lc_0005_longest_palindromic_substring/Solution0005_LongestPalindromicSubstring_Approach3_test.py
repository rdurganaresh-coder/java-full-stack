import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0005_longest_palindromic_substring/python'))

import pytest

from Solution0005_LongestPalindromicSubstring_Approach3 import Solution0005_LongestPalindromicSubstring_Approach3


def test_example1():
    assert Solution0005_LongestPalindromicSubstring_Approach3().longestPalindrome('babad') == 'bab'


def test_example2():
    assert Solution0005_LongestPalindromicSubstring_Approach3().longestPalindrome('cbbd') == 'bb'
