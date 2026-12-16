import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_3419_minimize_the_maximum_edge_weight_of_graph/python'))

import pytest

from Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1 import Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1


def test_example1():
    assert Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1().minMaxWeight(5, [[1, 0, 1], [2, 0, 2], [3, 0, 1], [4, 3, 1], [2, 1, 1]], 2) == 1


def test_example2():
    assert Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1().minMaxWeight(5, [[0, 1, 1], [0, 2, 2], [0, 3, 1], [0, 4, 1], [1, 2, 1], [1, 4, 1]], 1) == -1


def test_example3():
    assert Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1().minMaxWeight(5, [[1, 2, 1], [1, 3, 3], [1, 4, 5], [2, 3, 2], [3, 4, 2], [4, 0, 1]], 1) == 2


def test_example4():
    assert Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1().minMaxWeight(5, [[1, 2, 1], [1, 3, 3], [1, 4, 5], [2, 3, 2], [4, 0, 1]], 1) == -1
