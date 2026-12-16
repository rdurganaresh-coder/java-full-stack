import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1080_insufficient_nodes_in_root_to_leaf_paths/python'))

import pytest

from Solution1080_InsufficientNodesInRootToLeafPaths_Approach2 import Solution1080_InsufficientNodesInRootToLeafPaths_Approach2


def test_example1():
    assert Solution1080_InsufficientNodesInRootToLeafPaths_Approach2().sufficientSubset([1, 2, 3, 4, -99, -99, 7, 8, 9, -99, -99, 12, 13, -99, 14], 1) == [1, 2, 3, 4, None, None, 7, 8, 9, None, 14]


def test_example2():
    assert Solution1080_InsufficientNodesInRootToLeafPaths_Approach2().sufficientSubset([5, 4, 8, 11, None, 17, 4, 7, 1, None, None, 5, 3], 22) == [5, 4, 8, 11, None, 17, 4, 7, None, None, None, 5]


def test_example3():
    assert Solution1080_InsufficientNodesInRootToLeafPaths_Approach2().sufficientSubset([1, 2, -3, -5, None, 4, None], -1) == [1, None, -3, 4]
