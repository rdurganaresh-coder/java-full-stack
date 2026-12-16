import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3257_maximum_value_sum_by_placing_three_rooks_ii/python'))

import pytest

from Solution3257_MaximumValueSumByPlacingThreeRooksIi import Solution3257_MaximumValueSumByPlacingThreeRooksIi


def test_example1():
    assert Solution3257_MaximumValueSumByPlacingThreeRooksIi().maximumValueSum([[-3, 1, 1, 1], [-3, 1, -3, 1], [-3, 2, 1, 1]]) == 4


def test_example2():
    assert Solution3257_MaximumValueSumByPlacingThreeRooksIi().maximumValueSum([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == 15


def test_example3():
    assert Solution3257_MaximumValueSumByPlacingThreeRooksIi().maximumValueSum([[1, 1, 1], [1, 1, 1], [1, 1, 1]]) == 3
