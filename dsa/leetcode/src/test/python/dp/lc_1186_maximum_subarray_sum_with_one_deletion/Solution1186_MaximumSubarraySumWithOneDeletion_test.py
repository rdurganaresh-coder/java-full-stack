import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1186_maximum_subarray_sum_with_one_deletion/python'))

import pytest

from Solution1186_MaximumSubarraySumWithOneDeletion import Solution1186_MaximumSubarraySumWithOneDeletion


def test_example1():
    assert Solution1186_MaximumSubarraySumWithOneDeletion().maximumSum([1, -2, 0, 3]) == 4


def test_example2():
    assert Solution1186_MaximumSubarraySumWithOneDeletion().maximumSum([1, -2, -2, 3]) == 3


def test_example3():
    assert Solution1186_MaximumSubarraySumWithOneDeletion().maximumSum([-1, -1, -1, -1]) == -1
