import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3515_shortest_path_in_a_weighted_tree/python'))

import pytest

from Solution3515_ShortestPathInAWeightedTree_Approach2 import Solution3515_ShortestPathInAWeightedTree_Approach2


def test_example1():
    assert Solution3515_ShortestPathInAWeightedTree_Approach2().treeQueries(2, [[1, 2, 7]], [[2, 2], [1, 1, 2, 4], [2, 2]]) == [7, 4]


def test_example2():
    assert Solution3515_ShortestPathInAWeightedTree_Approach2().treeQueries(3, [[1, 2, 2], [1, 3, 4]], [[2, 1], [2, 3], [1, 1, 3, 7], [2, 2], [2, 3]]) == [0, 4, 2, 7]


def test_example3():
    assert Solution3515_ShortestPathInAWeightedTree_Approach2().treeQueries(4, [[1, 2, 2], [2, 3, 1], [3, 4, 5]], [[2, 4], [2, 3], [1, 2, 3, 3], [2, 2], [2, 3]]) == [8, 3, 2, 5]
