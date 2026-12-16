import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1761_minimum_degree_of_a_connected_trio_in_a_graph/python'))

import pytest

from Solution1761_MinimumDegreeOfAConnectedTrioInAGraph import Solution1761_MinimumDegreeOfAConnectedTrioInAGraph


def test_example1():
    assert Solution1761_MinimumDegreeOfAConnectedTrioInAGraph().minTrioDegree(6, [[1, 2], [1, 3], [3, 2], [4, 1], [5, 2], [3, 6]]) == 3


def test_example2():
    assert Solution1761_MinimumDegreeOfAConnectedTrioInAGraph().minTrioDegree(7, [[1, 3], [4, 1], [4, 3], [2, 5], [5, 6], [6, 7], [7, 5], [2, 6]]) == 0
