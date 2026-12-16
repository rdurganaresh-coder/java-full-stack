import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1011_capacity_to_ship_packages_within_d_days/python'))

import pytest

from Solution1011_CapacityToShipPackagesWithinDDays import Solution1011_CapacityToShipPackagesWithinDDays


def test_example1():
    assert Solution1011_CapacityToShipPackagesWithinDDays().shipWithinDays([1, 2, 3, 4, 5, 6, 7, 8, 9, 10], 5) == 15


def test_example2():
    assert Solution1011_CapacityToShipPackagesWithinDDays().shipWithinDays([3, 2, 2, 4, 1, 4], 3) == 6


def test_example3():
    assert Solution1011_CapacityToShipPackagesWithinDDays().shipWithinDays([1, 2, 3, 1, 1], 4) == 3
