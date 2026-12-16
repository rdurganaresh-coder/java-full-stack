import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2104_sum_of_subarray_ranges/python'))

import pytest

from Solution2104_SumOfSubarrayRanges_Approach2 import Solution2104_SumOfSubarrayRanges_Approach2


def test_example1():
    assert Solution2104_SumOfSubarrayRanges_Approach2().subArrayRanges([1, 2, 3]) == 4


def test_example2():
    assert Solution2104_SumOfSubarrayRanges_Approach2().subArrayRanges([1, 3, 3]) == 4


def test_example3():
    assert Solution2104_SumOfSubarrayRanges_Approach2().subArrayRanges([4, -2, -3, 4, 1]) == 59
