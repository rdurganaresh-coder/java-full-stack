import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree/python'))

import pytest

from Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1 import Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1


def test_example1():
    assert Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1().minOperationsQueries(7, [[0, 1, 1], [1, 2, 1], [2, 3, 1], [3, 4, 2], [4, 5, 2], [5, 6, 2]], [[0, 3], [3, 6], [2, 6], [0, 6]]) == [0, 0, 1, 3]


def test_example2():
    assert Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1().minOperationsQueries(8, [[1, 2, 6], [1, 3, 4], [2, 4, 6], [2, 5, 3], [3, 6, 6], [3, 0, 8], [7, 0, 2]], [[4, 6], [0, 4], [6, 5], [7, 4]]) == [1, 2, 2, 3]
