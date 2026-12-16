import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0907_sum_of_subarray_minimums/python'))

import pytest

from Solution0907_SumOfSubarrayMinimums import Solution0907_SumOfSubarrayMinimums


def test_example1():
    assert Solution0907_SumOfSubarrayMinimums().sumSubarrayMins([3, 1, 2, 4]) == 17


def test_example2():
    assert Solution0907_SumOfSubarrayMinimums().sumSubarrayMins([11, 81, 94, 43, 3]) == 444
