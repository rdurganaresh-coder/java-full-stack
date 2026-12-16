import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0053_maximum_subarray/python'))

import pytest

from Solution0053_MaximumSubarray_Approach2 import Solution0053_MaximumSubarray_Approach2


def test_example1():
    assert Solution0053_MaximumSubarray_Approach2().maxSubArray([-2, 1, -3, 4, -1, 2, 1, -5, 4]) == 6


def test_example2():
    assert Solution0053_MaximumSubarray_Approach2().maxSubArray([1]) == 1


def test_example3():
    assert Solution0053_MaximumSubarray_Approach2().maxSubArray([5, 4, -1, 7, 8]) == 23
