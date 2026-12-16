import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph/python'))

import pytest

from Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2 import Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2


def test_example1():
    assert Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2().getAncestors(8, [[0, 3], [0, 4], [1, 3], [2, 4], [2, 7], [3, 5], [3, 6], [3, 7], [4, 6]]) == [[], [], [], [0, 1], [0, 2], [0, 1, 3], [0, 1, 2, 3, 4], [0, 1, 2, 3]]


def test_example2():
    assert Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2().getAncestors(5, [[0, 1], [0, 2], [0, 3], [0, 4], [1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]) == [[], [0], [0, 1], [0, 1, 2], [0, 1, 2, 3]]
