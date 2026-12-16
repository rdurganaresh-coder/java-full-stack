import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0730_count_different_palindromic_subsequences/python'))

import pytest

from Solution0730_CountDifferentPalindromicSubsequences import Solution0730_CountDifferentPalindromicSubsequences


def test_example1():
    assert Solution0730_CountDifferentPalindromicSubsequences().countPalindromicSubsequences('bccb') == 6


def test_example2():
    assert Solution0730_CountDifferentPalindromicSubsequences().countPalindromicSubsequences('abcdabcdabcdabcdabcdabcdabcdabcddcbadcbadcbadcbadcbadcbadcbadcba') == 104860361
