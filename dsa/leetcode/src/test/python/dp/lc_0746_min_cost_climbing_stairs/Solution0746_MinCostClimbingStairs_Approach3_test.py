import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0746_min_cost_climbing_stairs/python'))

import pytest

from Solution0746_MinCostClimbingStairs_Approach3 import Solution0746_MinCostClimbingStairs_Approach3


def test_example1():
    assert Solution0746_MinCostClimbingStairs_Approach3().minCostClimbingStairs([10, 15, 20]) == 15


def test_example2():
    assert Solution0746_MinCostClimbingStairs_Approach3().minCostClimbingStairs([1, 100, 1, 1, 1, 100, 1, 1, 100, 1]) == 6
