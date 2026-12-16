import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3108_minimum_cost_walk_in_weighted_graph/python'))

import pytest

from Solution3108_MinimumCostWalkInWeightedGraph_Approach2 import Solution3108_MinimumCostWalkInWeightedGraph_Approach2


def test_example1():
    assert Solution3108_MinimumCostWalkInWeightedGraph_Approach2().minimumCost(5, [[0, 1, 7], [1, 3, 7], [1, 2, 1]], [[0, 3], [3, 4]]) == [1, -1]


def test_example2():
    assert Solution3108_MinimumCostWalkInWeightedGraph_Approach2().minimumCost(3, [[0, 2, 7], [0, 1, 15], [1, 2, 6], [1, 2, 1]], [[1, 2]]) == [0]
