import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2368_reachable_nodes_with_restrictions/python'))

import pytest

from Solution2368_ReachableNodesWithRestrictions import Solution2368_ReachableNodesWithRestrictions


def test_example1():
    assert Solution2368_ReachableNodesWithRestrictions().reachableNodes(7, [[0, 1], [1, 2], [3, 1], [4, 0], [0, 5], [5, 6]], [4, 5]) == 4


def test_example2():
    assert Solution2368_ReachableNodesWithRestrictions().reachableNodes(7, [[0, 1], [0, 2], [0, 5], [0, 4], [3, 2], [6, 5]], [4, 2, 1]) == 3
