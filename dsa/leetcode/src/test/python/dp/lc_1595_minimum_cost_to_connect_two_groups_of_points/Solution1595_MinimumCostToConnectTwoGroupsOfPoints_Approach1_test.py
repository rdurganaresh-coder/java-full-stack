import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1595_minimum_cost_to_connect_two_groups_of_points/python'))

import pytest

from Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1 import Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1


def test_example1():
    assert Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1().connectTwoGroups([[15, 96], [36, 2]]) == 17


def test_example2():
    assert Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1().connectTwoGroups([[1, 3, 5], [4, 1, 1], [1, 5, 3]]) == 4


def test_example3():
    assert Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1().connectTwoGroups([[2, 5, 1], [3, 4, 7], [8, 1, 2], [6, 2, 4], [3, 8, 8]]) == 10
