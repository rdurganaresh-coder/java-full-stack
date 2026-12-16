import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1856_maximum_subarray_min_product/python'))

import pytest

from Solution1856_MaximumSubarrayMinProduct import Solution1856_MaximumSubarrayMinProduct


def test_example1():
    assert Solution1856_MaximumSubarrayMinProduct().maxSumMinProduct([1, 2, 3, 2]) == 14


def test_example2():
    assert Solution1856_MaximumSubarrayMinProduct().maxSumMinProduct([2, 3, 3, 1, 2]) == 18


def test_example3():
    assert Solution1856_MaximumSubarrayMinProduct().maxSumMinProduct([3, 1, 5, 6, 4, 2]) == 60
