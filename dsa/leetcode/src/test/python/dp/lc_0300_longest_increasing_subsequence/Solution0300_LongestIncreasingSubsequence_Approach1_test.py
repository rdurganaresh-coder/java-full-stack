import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0300_longest_increasing_subsequence/python'))

import pytest

from Solution0300_LongestIncreasingSubsequence_Approach1 import Solution0300_LongestIncreasingSubsequence_Approach1


def test_example1():
    assert Solution0300_LongestIncreasingSubsequence_Approach1().lengthOfLIS([10, 9, 2, 5, 3, 7, 101, 18]) == 4


def test_example2():
    assert Solution0300_LongestIncreasingSubsequence_Approach1().lengthOfLIS([0, 1, 0, 3, 2, 3]) == 4


def test_example3():
    assert Solution0300_LongestIncreasingSubsequence_Approach1().lengthOfLIS([7, 7, 7, 7, 7, 7, 7]) == 1
