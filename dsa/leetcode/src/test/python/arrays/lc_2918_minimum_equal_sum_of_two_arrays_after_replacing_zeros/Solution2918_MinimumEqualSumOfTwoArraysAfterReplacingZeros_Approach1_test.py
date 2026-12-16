import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2918_minimum_equal_sum_of_two_arrays_after_replacing_zeros/python'))

import pytest

from Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1 import Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1


def test_example1():
    assert Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1().minSum([3, 2, 0, 1, 0], [6, 5, 0]) == 12


def test_example2():
    assert Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1().minSum([2, 0, 2, 0], [1, 4]) == -1
