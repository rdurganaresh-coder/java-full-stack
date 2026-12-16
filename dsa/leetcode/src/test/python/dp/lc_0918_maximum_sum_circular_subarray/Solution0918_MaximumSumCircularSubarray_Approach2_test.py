import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0918_maximum_sum_circular_subarray/python'))

import pytest

from Solution0918_MaximumSumCircularSubarray_Approach2 import Solution0918_MaximumSumCircularSubarray_Approach2


def test_example1():
    assert Solution0918_MaximumSumCircularSubarray_Approach2().maxSubarraySumCircular([1, -2, 3, -2]) == 3


def test_example2():
    assert Solution0918_MaximumSumCircularSubarray_Approach2().maxSubarraySumCircular([5, -3, 5]) == 10


def test_example3():
    assert Solution0918_MaximumSumCircularSubarray_Approach2().maxSubarraySumCircular([-3, -2, -3]) == -2
