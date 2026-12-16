import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2335_minimum_amount_of_time_to_fill_cups/python'))

import pytest

from Solution2335_MinimumAmountOfTimeToFillCups import Solution2335_MinimumAmountOfTimeToFillCups


def test_example1():
    assert Solution2335_MinimumAmountOfTimeToFillCups().fillCups([1, 4, 2]) == 4


def test_example2():
    assert Solution2335_MinimumAmountOfTimeToFillCups().fillCups([5, 4, 4]) == 7


def test_example3():
    assert Solution2335_MinimumAmountOfTimeToFillCups().fillCups([5, 0, 0]) == 5
