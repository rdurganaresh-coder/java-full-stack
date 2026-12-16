import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1508_range_sum_of_sorted_subarray_sums/python'))

import pytest

from Solution1508_RangeSumOfSortedSubarraySums_Approach2 import Solution1508_RangeSumOfSortedSubarraySums_Approach2


def test_example1():
    assert Solution1508_RangeSumOfSortedSubarraySums_Approach2().rangeSum([1, 2, 3, 4], 4, 1, 5) == 13


def test_example2():
    assert Solution1508_RangeSumOfSortedSubarraySums_Approach2().rangeSum([1, 2, 3, 4], 4, 3, 4) == 6


def test_example3():
    assert Solution1508_RangeSumOfSortedSubarraySums_Approach2().rangeSum([1, 2, 3, 4], 4, 1, 10) == 50
