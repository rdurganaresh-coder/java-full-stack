import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0409_longest_palindrome/python'))

import pytest

from Solution0409_LongestPalindrome_Approach1 import Solution0409_LongestPalindrome_Approach1


def test_example1():
    assert Solution0409_LongestPalindrome_Approach1().longestPalindrome('abccccdd') == 7


def test_example2():
    assert Solution0409_LongestPalindrome_Approach1().longestPalindrome('a') == 1
