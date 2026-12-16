import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2958_length_of_longest_subarray_with_at_most_k_frequency/python'))

import pytest

from Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2 import Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2


def test_example1():
    assert Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2().maxSubarrayLength([1, 2, 3, 1, 2, 3, 1, 2], 2) == 6


def test_example2():
    assert Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2().maxSubarrayLength([1, 2, 1, 2, 1, 2, 1, 2], 1) == 2


def test_example3():
    assert Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2().maxSubarrayLength([5, 5, 5, 5, 5, 5, 5], 4) == 4
