import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2110_number_of_smooth_descent_periods_of_a_stock/python'))

import pytest

from Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3 import Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3


def test_example1():
    assert Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3().getDescentPeriods([3, 2, 1, 4]) == 7


def test_example2():
    assert Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3().getDescentPeriods([8, 6, 7, 7]) == 4


def test_example3():
    assert Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3().getDescentPeriods([1]) == 1
