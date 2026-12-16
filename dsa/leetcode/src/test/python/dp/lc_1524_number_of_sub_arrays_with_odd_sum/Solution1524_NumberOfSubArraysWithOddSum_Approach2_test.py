import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1524_number_of_sub_arrays_with_odd_sum/python'))

import pytest

from Solution1524_NumberOfSubArraysWithOddSum_Approach2 import Solution1524_NumberOfSubArraysWithOddSum_Approach2


def test_example1():
    assert Solution1524_NumberOfSubArraysWithOddSum_Approach2().numOfSubarrays([1, 3, 5]) == 4


def test_example2():
    assert Solution1524_NumberOfSubArraysWithOddSum_Approach2().numOfSubarrays([2, 4, 6]) == 0


def test_example3():
    assert Solution1524_NumberOfSubArraysWithOddSum_Approach2().numOfSubarrays([1, 2, 3, 4, 5, 6, 7]) == 16
