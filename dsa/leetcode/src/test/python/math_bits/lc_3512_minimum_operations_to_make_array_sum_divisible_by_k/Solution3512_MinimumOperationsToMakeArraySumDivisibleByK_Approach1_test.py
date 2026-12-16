import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3512_minimum_operations_to_make_array_sum_divisible_by_k/python'))

import pytest

from Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1 import Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1


def test_example1():
    assert Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1().minOperations([3, 9, 7], 5) == 4


def test_example2():
    assert Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1().minOperations([4, 1, 3], 4) == 0


def test_example3():
    assert Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1().minOperations([3, 2], 6) == 5
