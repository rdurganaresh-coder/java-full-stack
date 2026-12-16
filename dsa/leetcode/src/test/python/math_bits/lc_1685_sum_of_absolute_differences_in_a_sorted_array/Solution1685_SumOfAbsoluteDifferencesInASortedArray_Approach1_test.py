import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1685_sum_of_absolute_differences_in_a_sorted_array/python'))

import pytest

from Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1 import Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1


def test_example1():
    assert Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1().getSumAbsoluteDifferences([2, 3, 5]) == [4, 3, 5]


def test_example2():
    assert Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1().getSumAbsoluteDifferences([1, 4, 6, 8, 10]) == [24, 15, 13, 15, 21]
