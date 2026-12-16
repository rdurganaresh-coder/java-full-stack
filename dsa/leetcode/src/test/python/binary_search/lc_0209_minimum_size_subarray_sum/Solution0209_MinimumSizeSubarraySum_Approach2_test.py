import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0209_minimum_size_subarray_sum/python'))

import pytest

from Solution0209_MinimumSizeSubarraySum_Approach2 import Solution0209_MinimumSizeSubarraySum_Approach2


def test_example1():
    assert Solution0209_MinimumSizeSubarraySum_Approach2().minSubArrayLen(7, [2, 3, 1, 2, 4, 3]) == 2


def test_example2():
    assert Solution0209_MinimumSizeSubarraySum_Approach2().minSubArrayLen(4, [1, 4, 4]) == 1


def test_example3():
    assert Solution0209_MinimumSizeSubarraySum_Approach2().minSubArrayLen(11, [1, 1, 1, 1, 1, 1, 1, 1]) == 0
