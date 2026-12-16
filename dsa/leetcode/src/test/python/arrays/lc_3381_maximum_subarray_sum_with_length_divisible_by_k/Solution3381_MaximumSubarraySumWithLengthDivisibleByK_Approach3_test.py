import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3381_maximum_subarray_sum_with_length_divisible_by_k/python'))

import pytest

from Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3 import Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3


def test_example1():
    assert Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3().maxSubarraySum([1, 2], 1) == 3


def test_example2():
    assert Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3().maxSubarraySum([-1, -2, -3, -4, -5], 4) == -10


def test_example3():
    assert Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3().maxSubarraySum([-5, 1, 2, -3, 4], 2) == 4
