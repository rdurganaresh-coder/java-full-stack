import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1776_car_fleet_ii/python'))

import pytest

from Solution1776_CarFleetIi_Approach3 import Solution1776_CarFleetIi_Approach3


def test_example1():
    assert Solution1776_CarFleetIi_Approach3().getCollisionTimes([[1, 2], [2, 1], [4, 3], [7, 2]]) == [1.0, -1.0, 3.0, -1.0]


def test_example2():
    assert Solution1776_CarFleetIi_Approach3().getCollisionTimes([[3, 4], [5, 4], [6, 3], [9, 1]]) == [2.0, 1.0, 1.5, -1.0]
