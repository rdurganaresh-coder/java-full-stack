import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0145_binary_tree_postorder_traversal/python'))

import pytest

from Solution0145_BinaryTreePostorderTraversal_Approach3 import Solution0145_BinaryTreePostorderTraversal_Approach3


def test_example1():
    assert Solution0145_BinaryTreePostorderTraversal_Approach3().postorderTraversal([1, None, 2, 3]) == [3, 2, 1]


def test_example2():
    assert Solution0145_BinaryTreePostorderTraversal_Approach3().postorderTraversal([1, 2, 3, 4, 5, None, 8, None, None, 6, 7, 9]) == [4, 6, 7, 5, 2, 9, 8, 3, 1]


def test_example3():
    assert Solution0145_BinaryTreePostorderTraversal_Approach3().postorderTraversal([]) == []


def test_example4():
    assert Solution0145_BinaryTreePostorderTraversal_Approach3().postorderTraversal([1]) == [1]
