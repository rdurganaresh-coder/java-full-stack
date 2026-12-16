import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0105_construct_binary_tree_from_preorder_and_inorder_traversal/python'))

import pytest

from Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2 import Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2


def test_example1():
    assert Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2().buildTree([3, 9, 20, 15, 7], [9, 3, 15, 20, 7]) == [3, 9, 20, None, None, 15, 7]


def test_example2():
    assert Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2().buildTree([-1], [-1]) == [-1]
