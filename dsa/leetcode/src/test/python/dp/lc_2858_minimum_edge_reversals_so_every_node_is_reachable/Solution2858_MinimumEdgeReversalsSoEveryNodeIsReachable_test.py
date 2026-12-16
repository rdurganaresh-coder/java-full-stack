import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2858_minimum_edge_reversals_so_every_node_is_reachable/python'))

import pytest

from Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable import Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable


def test_example1():
    assert Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable().minEdgeReversals(4, [[2, 0], [2, 1], [1, 3]]) == [1, 1, 0, 2]


def test_example2():
    assert Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable().minEdgeReversals(3, [[1, 2], [2, 0]]) == [2, 0, 1]
