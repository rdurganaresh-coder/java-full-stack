import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2876_count_visited_nodes_in_a_directed_graph/python'))

import pytest

from Solution2876_CountVisitedNodesInADirectedGraph_Approach1 import Solution2876_CountVisitedNodesInADirectedGraph_Approach1


def test_example1():
    assert Solution2876_CountVisitedNodesInADirectedGraph_Approach1().countVisitedNodes([1, 2, 0, 0]) == [3, 3, 3, 4]


def test_example2():
    assert Solution2876_CountVisitedNodesInADirectedGraph_Approach1().countVisitedNodes([1, 2, 3, 4, 0]) == [5, 5, 5, 5, 5]
