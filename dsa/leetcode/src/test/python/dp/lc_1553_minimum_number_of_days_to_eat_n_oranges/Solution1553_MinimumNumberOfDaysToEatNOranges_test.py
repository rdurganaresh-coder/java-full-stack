import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1553_minimum_number_of_days_to_eat_n_oranges/python'))

import pytest

from Solution1553_MinimumNumberOfDaysToEatNOranges import Solution1553_MinimumNumberOfDaysToEatNOranges


def test_example1():
    assert Solution1553_MinimumNumberOfDaysToEatNOranges().minDays(10) == 4


def test_example2():
    assert Solution1553_MinimumNumberOfDaysToEatNOranges().minDays(6) == 3
