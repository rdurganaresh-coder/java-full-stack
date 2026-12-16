import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2014_longest_subsequence_repeated_k_times/python'))

import pytest

from Solution2014_LongestSubsequenceRepeatedKTimes_Approach3 import Solution2014_LongestSubsequenceRepeatedKTimes_Approach3


def test_example1():
    assert Solution2014_LongestSubsequenceRepeatedKTimes_Approach3().longestSubsequenceRepeatedK('letsleetcode', 2) == 'let'


def test_example2():
    assert Solution2014_LongestSubsequenceRepeatedKTimes_Approach3().longestSubsequenceRepeatedK('bb', 2) == 'b'


def test_example3():
    assert Solution2014_LongestSubsequenceRepeatedKTimes_Approach3().longestSubsequenceRepeatedK('ab', 2) == ''
