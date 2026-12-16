import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2699_modify_graph_edge_weights/python'))

import pytest

from Solution2699_ModifyGraphEdgeWeights_Approach1 import Solution2699_ModifyGraphEdgeWeights_Approach1


def test_example1():
    assert sorted(map(repr, Solution2699_ModifyGraphEdgeWeights_Approach1().modifiedGraphEdges(5, [[4, 1, -1], [2, 0, -1], [0, 3, -1], [4, 3, -1]], 0, 1, 5))) == sorted(map(repr, [[4, 1, 1], [2, 0, 1], [0, 3, 3], [4, 3, 1]]))


def test_example2():
    assert sorted(map(repr, Solution2699_ModifyGraphEdgeWeights_Approach1().modifiedGraphEdges(3, [[0, 1, -1], [0, 2, 5]], 0, 2, 6))) == sorted(map(repr, []))


def test_example3():
    assert sorted(map(repr, Solution2699_ModifyGraphEdgeWeights_Approach1().modifiedGraphEdges(4, [[1, 0, 4], [1, 2, 3], [2, 3, 5], [0, 3, -1]], 0, 2, 6))) == sorted(map(repr, [[1, 0, 4], [1, 2, 3], [2, 3, 5], [0, 3, 1]]))
