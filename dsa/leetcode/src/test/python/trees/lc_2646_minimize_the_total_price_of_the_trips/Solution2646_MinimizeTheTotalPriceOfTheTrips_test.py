import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2646_minimize_the_total_price_of_the_trips/python'))

import pytest

from Solution2646_MinimizeTheTotalPriceOfTheTrips import Solution2646_MinimizeTheTotalPriceOfTheTrips


def test_example1():
    assert Solution2646_MinimizeTheTotalPriceOfTheTrips().minimumTotalPrice(4, [[0, 1], [1, 2], [1, 3]], [2, 2, 10, 6], [[0, 3], [2, 1], [2, 3]]) == 23


def test_example2():
    assert Solution2646_MinimizeTheTotalPriceOfTheTrips().minimumTotalPrice(2, [[0, 1]], [2, 2], [[0, 0]]) == 1
