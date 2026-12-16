import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1143_longest_common_subsequence/python'))

import pytest

from Solution1143_LongestCommonSubsequence import Solution1143_LongestCommonSubsequence


def test_example1():
    assert Solution1143_LongestCommonSubsequence().longestCommonSubsequence('abcde', 'ace') == 3


def test_example2():
    assert Solution1143_LongestCommonSubsequence().longestCommonSubsequence('abc', 'abc') == 3


def test_example3():
    assert Solution1143_LongestCommonSubsequence().longestCommonSubsequence('abc', 'def') == 0
