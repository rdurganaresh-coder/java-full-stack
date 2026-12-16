import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1360_number_of_days_between_two_dates/python'))

import pytest

from Solution1360_NumberOfDaysBetweenTwoDates import Solution1360_NumberOfDaysBetweenTwoDates


def test_example1():
    assert Solution1360_NumberOfDaysBetweenTwoDates().daysBetweenDates('2019-06-29', '2019-06-30') == 1


def test_example2():
    assert Solution1360_NumberOfDaysBetweenTwoDates().daysBetweenDates('2020-01-15', '2019-12-31') == 15
