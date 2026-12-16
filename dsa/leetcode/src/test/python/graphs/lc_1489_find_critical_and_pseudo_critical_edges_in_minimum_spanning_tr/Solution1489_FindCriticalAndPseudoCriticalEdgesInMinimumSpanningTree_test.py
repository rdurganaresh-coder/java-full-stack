import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr/python'))

import pytest

from Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree import Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree


def test_example1():
    assert sorted(map(repr, Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree().findCriticalAndPseudoCriticalEdges(5, [[0, 1, 1], [1, 2, 1], [2, 3, 2], [0, 3, 2], [0, 4, 3], [3, 4, 3], [1, 4, 6]]))) == sorted(map(repr, [[0, 1], [2, 3, 4, 5]]))


def test_example2():
    assert sorted(map(repr, Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree().findCriticalAndPseudoCriticalEdges(4, [[0, 1, 1], [1, 2, 1], [2, 3, 1], [0, 3, 1]]))) == sorted(map(repr, [[], [0, 1, 2, 3]]))
