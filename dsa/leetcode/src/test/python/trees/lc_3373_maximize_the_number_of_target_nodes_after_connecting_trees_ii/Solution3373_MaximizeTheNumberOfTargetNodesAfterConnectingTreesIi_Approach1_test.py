import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii/python'))

import pytest

from Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1 import Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1


def test_example1():
    assert Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1().maxTargetNodes([[0, 1], [0, 2], [2, 3], [2, 4]], [[0, 1], [0, 2], [0, 3], [2, 7], [1, 4], [4, 5], [4, 6]]) == [8, 7, 7, 8, 8]


def test_example2():
    assert Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1().maxTargetNodes([[0, 1], [0, 2], [0, 3], [0, 4]], [[0, 1], [1, 2], [2, 3]]) == [3, 6, 6, 6, 6]
