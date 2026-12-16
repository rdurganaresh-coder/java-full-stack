import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1627_graph_connectivity_with_threshold/python'))

import pytest

from Solution1627_GraphConnectivityWithThreshold_Approach2 import Solution1627_GraphConnectivityWithThreshold_Approach2


def test_example1():
    assert Solution1627_GraphConnectivityWithThreshold_Approach2().areConnected(6, 2, [[1, 4], [2, 5], [3, 6]]) == [False, False, True]


def test_example2():
    assert Solution1627_GraphConnectivityWithThreshold_Approach2().areConnected(6, 0, [[4, 5], [3, 4], [3, 2], [2, 6], [1, 3]]) == [True, True, True, True, True]


def test_example3():
    assert Solution1627_GraphConnectivityWithThreshold_Approach2().areConnected(5, 1, [[4, 5], [4, 5], [3, 2], [2, 3], [3, 4]]) == [False, False, False, False, False]
