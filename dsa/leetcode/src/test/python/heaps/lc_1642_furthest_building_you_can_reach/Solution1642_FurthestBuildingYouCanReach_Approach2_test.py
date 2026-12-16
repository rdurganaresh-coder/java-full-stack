import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1642_furthest_building_you_can_reach/python'))

import pytest

from Solution1642_FurthestBuildingYouCanReach_Approach2 import Solution1642_FurthestBuildingYouCanReach_Approach2


def test_example1():
    assert Solution1642_FurthestBuildingYouCanReach_Approach2().furthestBuilding([4, 2, 7, 6, 9, 14, 12], 5, 1) == 4


def test_example2():
    assert Solution1642_FurthestBuildingYouCanReach_Approach2().furthestBuilding([4, 12, 2, 7, 3, 18, 20, 3, 19], 10, 2) == 7


def test_example3():
    assert Solution1642_FurthestBuildingYouCanReach_Approach2().furthestBuilding([14, 3, 19, 3], 17, 0) == 3
