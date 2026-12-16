import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3409_longest_subsequence_with_decreasing_adjacent_difference/python'))

import pytest

from Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2 import Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2


def test_example1():
    assert Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2().longestSubsequence([16, 6, 3]) == 3


def test_example2():
    assert Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2().longestSubsequence([6, 5, 3, 4, 2, 1]) == 4


def test_example3():
    assert Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2().longestSubsequence([10, 20, 10, 19, 10, 20]) == 5
