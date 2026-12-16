import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1109_corporate_flight_bookings/python'))

import pytest

from Solution1109_CorporateFlightBookings import Solution1109_CorporateFlightBookings


def test_example1():
    assert Solution1109_CorporateFlightBookings().corpFlightBookings([[1, 2, 10], [2, 3, 20], [2, 5, 25]], 5) == [10, 55, 45, 25, 25]


def test_example2():
    assert Solution1109_CorporateFlightBookings().corpFlightBookings([[1, 2, 10], [2, 2, 15]], 2) == [10, 25]
