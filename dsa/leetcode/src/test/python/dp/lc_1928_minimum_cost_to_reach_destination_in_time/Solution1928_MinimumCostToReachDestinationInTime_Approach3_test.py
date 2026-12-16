import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1928_minimum_cost_to_reach_destination_in_time/python'))

import pytest

from Solution1928_MinimumCostToReachDestinationInTime_Approach3 import Solution1928_MinimumCostToReachDestinationInTime_Approach3


def test_example1():
    assert Solution1928_MinimumCostToReachDestinationInTime_Approach3().minCost(30, [[0, 1, 10], [1, 2, 10], [2, 5, 10], [0, 3, 1], [3, 4, 10], [4, 5, 15]], [5, 1, 2, 20, 20, 3]) == 11


def test_example2():
    assert Solution1928_MinimumCostToReachDestinationInTime_Approach3().minCost(29, [[0, 1, 10], [1, 2, 10], [2, 5, 10], [0, 3, 1], [3, 4, 10], [4, 5, 15]], [5, 1, 2, 20, 20, 3]) == 48


def test_example3():
    assert Solution1928_MinimumCostToReachDestinationInTime_Approach3().minCost(25, [[0, 1, 10], [1, 2, 10], [2, 5, 10], [0, 3, 1], [3, 4, 10], [4, 5, 15]], [5, 1, 2, 20, 20, 3]) == -1
