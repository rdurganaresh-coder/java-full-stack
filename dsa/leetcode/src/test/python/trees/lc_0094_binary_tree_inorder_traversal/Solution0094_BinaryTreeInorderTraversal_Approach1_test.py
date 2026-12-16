import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0094_binary_tree_inorder_traversal/python'))

import pytest

from Solution0094_BinaryTreeInorderTraversal_Approach1 import Solution0094_BinaryTreeInorderTraversal_Approach1


def test_example1():
    assert Solution0094_BinaryTreeInorderTraversal_Approach1().inorderTraversal([1, None, 2, 3]) == [1, 3, 2]


def test_example2():
    assert Solution0094_BinaryTreeInorderTraversal_Approach1().inorderTraversal([1, 2, 3, 4, 5, None, 8, None, None, 6, 7, 9]) == [4, 2, 6, 5, 7, 1, 3, 9, 8]


def test_example3():
    assert Solution0094_BinaryTreeInorderTraversal_Approach1().inorderTraversal([]) == []


def test_example4():
    assert Solution0094_BinaryTreeInorderTraversal_Approach1().inorderTraversal([1]) == [1]
