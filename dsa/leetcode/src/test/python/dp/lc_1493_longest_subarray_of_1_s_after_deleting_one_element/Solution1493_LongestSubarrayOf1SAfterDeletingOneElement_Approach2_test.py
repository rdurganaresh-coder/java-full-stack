import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1493_longest_subarray_of_1_s_after_deleting_one_element/python'))

import pytest

from Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2 import Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2


def test_example1():
    assert Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2().longestSubarray([1, 1, 0, 1]) == 3


def test_example2():
    assert Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2().longestSubarray([0, 1, 1, 1, 0, 1, 1, 0, 1]) == 5


def test_example3():
    assert Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach2().longestSubarray([1, 1, 1]) == 2
