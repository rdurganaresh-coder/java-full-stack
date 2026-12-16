import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0236_lowest_common_ancestor_of_a_binary_tree/python'))

import pytest

from Solution0236_LowestCommonAncestorOfABinaryTree_Approach2 import Solution0236_LowestCommonAncestorOfABinaryTree_Approach2


def test_example1():
    assert Solution0236_LowestCommonAncestorOfABinaryTree_Approach2().lowestCommonAncestor([3, 5, 1, 6, 2, 0, 8, None, None, 7, 4], 5, 1) == 3


def test_example2():
    assert Solution0236_LowestCommonAncestorOfABinaryTree_Approach2().lowestCommonAncestor([3, 5, 1, 6, 2, 0, 8, None, None, 7, 4], 5, 4) == 5


def test_example3():
    assert Solution0236_LowestCommonAncestorOfABinaryTree_Approach2().lowestCommonAncestor([1, 2], 1, 2) == 1
