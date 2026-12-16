import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3364_minimum_positive_sum_subarray/python'))

import pytest

from Solution3364_MinimumPositiveSumSubarray_Approach2 import Solution3364_MinimumPositiveSumSubarray_Approach2


def test_example1():
    assert Solution3364_MinimumPositiveSumSubarray_Approach2().minimumSumSubarray([3, -2, 1, 4], 2, 3) == 1


def test_example2():
    assert Solution3364_MinimumPositiveSumSubarray_Approach2().minimumSumSubarray([-2, 2, -3, 1], 2, 3) == -1


def test_example3():
    assert Solution3364_MinimumPositiveSumSubarray_Approach2().minimumSumSubarray([1, 2, 3, 4], 2, 4) == 3
