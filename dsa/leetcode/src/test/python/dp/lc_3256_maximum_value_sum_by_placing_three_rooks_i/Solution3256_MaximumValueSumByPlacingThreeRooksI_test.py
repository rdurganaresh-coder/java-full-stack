import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3256_maximum_value_sum_by_placing_three_rooks_i/python'))

import pytest

from Solution3256_MaximumValueSumByPlacingThreeRooksI import Solution3256_MaximumValueSumByPlacingThreeRooksI


def test_example1():
    assert Solution3256_MaximumValueSumByPlacingThreeRooksI().maximumValueSum([[-3, 1, 1, 1], [-3, 1, -3, 1], [-3, 2, 1, 1]]) == 4


def test_example2():
    assert Solution3256_MaximumValueSumByPlacingThreeRooksI().maximumValueSum([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == 15


def test_example3():
    assert Solution3256_MaximumValueSumByPlacingThreeRooksI().maximumValueSum([[1, 1, 1], [1, 1, 1], [1, 1, 1]]) == 3
