import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0787_cheapest_flights_within_k_stops/python'))

import pytest

from Solution0787_CheapestFlightsWithinKStops_Approach1 import Solution0787_CheapestFlightsWithinKStops_Approach1


def test_example1():
    assert Solution0787_CheapestFlightsWithinKStops_Approach1().findCheapestPrice(4, [[0, 1, 100], [1, 2, 100], [2, 0, 100], [1, 3, 600], [2, 3, 200]], 0, 3, 1) == 700


def test_example2():
    assert Solution0787_CheapestFlightsWithinKStops_Approach1().findCheapestPrice(3, [[0, 1, 100], [1, 2, 100], [0, 2, 500]], 0, 2, 1) == 200


def test_example3():
    assert Solution0787_CheapestFlightsWithinKStops_Approach1().findCheapestPrice(3, [[0, 1, 100], [1, 2, 100], [0, 2, 500]], 0, 2, 0) == 500
