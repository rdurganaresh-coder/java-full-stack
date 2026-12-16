import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2508_add_edges_to_make_degrees_of_all_nodes_even/python'))

import pytest

from Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2 import Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2


def test_example1():
    assert Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2().isPossible(5, [[1, 2], [2, 3], [3, 4], [4, 2], [1, 4], [2, 5]]) == True


def test_example2():
    assert Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2().isPossible(4, [[1, 2], [3, 4]]) == True


def test_example3():
    assert Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2().isPossible(4, [[1, 2], [1, 3], [1, 4]]) == False
