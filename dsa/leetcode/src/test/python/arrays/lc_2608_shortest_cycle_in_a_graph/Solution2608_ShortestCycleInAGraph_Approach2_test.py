import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2608_shortest_cycle_in_a_graph/python'))

import pytest

from Solution2608_ShortestCycleInAGraph_Approach2 import Solution2608_ShortestCycleInAGraph_Approach2


def test_example1():
    assert Solution2608_ShortestCycleInAGraph_Approach2().findShortestCycle(7, [[0, 1], [1, 2], [2, 0], [3, 4], [4, 5], [5, 6], [6, 3]]) == 3


def test_example2():
    assert Solution2608_ShortestCycleInAGraph_Approach2().findShortestCycle(4, [[0, 1], [0, 2]]) == -1
