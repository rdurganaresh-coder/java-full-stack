import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3502_minimum_cost_to_reach_every_position/python'))

import pytest

from Solution3502_MinimumCostToReachEveryPosition_Approach1 import Solution3502_MinimumCostToReachEveryPosition_Approach1


def test_example1():
    assert Solution3502_MinimumCostToReachEveryPosition_Approach1().minCosts([5, 3, 4, 1, 3, 2]) == [5, 3, 3, 1, 1, 1]


def test_example2():
    assert Solution3502_MinimumCostToReachEveryPosition_Approach1().minCosts([1, 2, 4, 6, 7]) == [1, 1, 1, 1, 1]
