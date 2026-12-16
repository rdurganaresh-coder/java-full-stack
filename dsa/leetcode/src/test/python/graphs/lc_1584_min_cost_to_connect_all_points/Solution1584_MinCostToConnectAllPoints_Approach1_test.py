import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1584_min_cost_to_connect_all_points/python'))

import pytest

from Solution1584_MinCostToConnectAllPoints_Approach1 import Solution1584_MinCostToConnectAllPoints_Approach1


def test_example1():
    assert Solution1584_MinCostToConnectAllPoints_Approach1().minCostConnectPoints([[0, 0], [2, 2], [3, 10], [5, 2], [7, 0]]) == 20


def test_example2():
    assert Solution1584_MinCostToConnectAllPoints_Approach1().minCostConnectPoints([[3, 12], [-2, 5], [-4, 1]]) == 18
