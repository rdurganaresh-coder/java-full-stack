import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0987_vertical_order_traversal_of_a_binary_tree/python'))

import pytest

from Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1 import Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1


def test_example1():
    assert Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1().verticalTraversal([3, 9, 20, None, None, 15, 7]) == [[9], [3, 15], [20], [7]]


def test_example2():
    assert Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1().verticalTraversal([1, 2, 3, 4, 5, 6, 7]) == [[4], [2], [1, 5, 6], [3], [7]]


def test_example3():
    assert Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1().verticalTraversal([1, 2, 3, 4, 6, 5, 7]) == [[4], [2], [1, 5, 6], [3], [7]]
