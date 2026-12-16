import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0871_minimum_number_of_refueling_stops/python'))

import pytest

from Solution0871_MinimumNumberOfRefuelingStops_Approach1 import Solution0871_MinimumNumberOfRefuelingStops_Approach1


def test_example1():
    assert Solution0871_MinimumNumberOfRefuelingStops_Approach1().minRefuelStops(1, 1, []) == 0


def test_example2():
    assert Solution0871_MinimumNumberOfRefuelingStops_Approach1().minRefuelStops(100, 1, [[10, 100]]) == -1


def test_example3():
    assert Solution0871_MinimumNumberOfRefuelingStops_Approach1().minRefuelStops(100, 10, [[10, 60], [20, 30], [30, 30], [60, 40]]) == 2
