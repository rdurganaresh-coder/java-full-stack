import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2311_longest_binary_subsequence_less_than_or_equal_to_k/python'))

import pytest

from Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1 import Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1


def test_example1():
    assert Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1().longestSubsequence('1001010', 5) == 5


def test_example2():
    assert Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1().longestSubsequence('00101001', 1) == 6
