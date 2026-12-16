import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid/python'))

import pytest

from Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2 import Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2


def test_example1():
    assert Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2().minCost([1, 0], [2, 3], [5, 4, 3], [8, 2, 6, 7]) == 18


def test_example2():
    assert Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2().minCost([0, 0], [0, 0], [5], [26]) == 0
