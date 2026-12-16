import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1184_distance_between_bus_stops/python'))

import pytest

from Solution1184_DistanceBetweenBusStops_Approach1 import Solution1184_DistanceBetweenBusStops_Approach1


def test_example1():
    assert Solution1184_DistanceBetweenBusStops_Approach1().distanceBetweenBusStops([1, 2, 3, 4], 0, 1) == 1


def test_example2():
    assert Solution1184_DistanceBetweenBusStops_Approach1().distanceBetweenBusStops([1, 2, 3, 4], 0, 2) == 3


def test_example3():
    assert Solution1184_DistanceBetweenBusStops_Approach1().distanceBetweenBusStops([1, 2, 3, 4], 0, 3) == 4
