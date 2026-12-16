import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0983_minimum_cost_for_tickets/python'))

import pytest

from Solution0983_MinimumCostForTickets import Solution0983_MinimumCostForTickets


def test_example1():
    assert Solution0983_MinimumCostForTickets().mincostTickets([1, 4, 6, 7, 8, 20], [2, 7, 15]) == 11


def test_example2():
    assert Solution0983_MinimumCostForTickets().mincostTickets([1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 30, 31], [2, 7, 15]) == 17
