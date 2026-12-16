import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0882_reachable_nodes_in_subdivided_graph/python'))

import pytest

from Solution0882_ReachableNodesInSubdividedGraph_Approach3 import Solution0882_ReachableNodesInSubdividedGraph_Approach3


def test_example1():
    assert Solution0882_ReachableNodesInSubdividedGraph_Approach3().reachableNodes([[0, 1, 10], [0, 2, 1], [1, 2, 2]], 6, 3) == 13


def test_example2():
    assert Solution0882_ReachableNodesInSubdividedGraph_Approach3().reachableNodes([[0, 1, 4], [1, 2, 6], [0, 2, 8], [1, 3, 1]], 10, 4) == 23


def test_example3():
    assert Solution0882_ReachableNodesInSubdividedGraph_Approach3().reachableNodes([[1, 2, 4], [1, 4, 5], [1, 3, 1], [2, 3, 4], [3, 4, 5]], 17, 5) == 1
