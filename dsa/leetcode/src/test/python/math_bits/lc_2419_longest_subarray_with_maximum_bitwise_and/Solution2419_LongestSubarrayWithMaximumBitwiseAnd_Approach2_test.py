import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2419_longest_subarray_with_maximum_bitwise_and/python'))

import pytest

from Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2 import Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2


def test_example1():
    assert Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2().longestSubarray([1, 2, 3, 3, 2, 2]) == 2


def test_example2():
    assert Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2().longestSubarray([1, 2, 3, 4]) == 1
