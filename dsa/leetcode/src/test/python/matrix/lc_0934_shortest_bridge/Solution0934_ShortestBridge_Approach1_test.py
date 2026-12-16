import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0934_shortest_bridge/python'))

import pytest

from Solution0934_ShortestBridge_Approach1 import Solution0934_ShortestBridge_Approach1


def test_example1():
    assert Solution0934_ShortestBridge_Approach1().shortestBridge([[0, 1], [1, 0]]) == 1


def test_example2():
    assert Solution0934_ShortestBridge_Approach1().shortestBridge([[0, 1, 0], [0, 0, 0], [0, 0, 1]]) == 2


def test_example3():
    assert Solution0934_ShortestBridge_Approach1().shortestBridge([[1, 1, 1, 1, 1], [1, 0, 0, 0, 1], [1, 0, 1, 0, 1], [1, 0, 0, 0, 1], [1, 1, 1, 1, 1]]) == 1
