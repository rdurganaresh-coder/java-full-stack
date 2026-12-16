import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0516_longest_palindromic_subsequence/python'))

import pytest

from Solution0516_LongestPalindromicSubsequence_Approach2 import Solution0516_LongestPalindromicSubsequence_Approach2


def test_example1():
    assert Solution0516_LongestPalindromicSubsequence_Approach2().longestPalindromeSubseq('bbbab') == 4


def test_example2():
    assert Solution0516_LongestPalindromicSubsequence_Approach2().longestPalindromeSubseq('cbbd') == 2
