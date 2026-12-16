import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1438_longest_continuous_subarray_with_absolute_diff_less_than_or_eq/python'))

import pytest

from Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2 import Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2


def test_example1():
    assert Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2().longestSubarray([8, 2, 4, 7], 4) == 2


def test_example2():
    assert Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2().longestSubarray([10, 1, 2, 4, 7, 2], 5) == 4


def test_example3():
    assert Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach2().longestSubarray([4, 2, 2, 2, 4, 4, 2, 2], 0) == 3
