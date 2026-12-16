import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1361_validate_binary_tree_nodes/python'))

import pytest

from Solution1361_ValidateBinaryTreeNodes_Approach3 import Solution1361_ValidateBinaryTreeNodes_Approach3


def test_example1():
    assert Solution1361_ValidateBinaryTreeNodes_Approach3().validateBinaryTreeNodes(4, [1, -1, 3, -1], [2, -1, -1, -1]) == True


def test_example2():
    assert Solution1361_ValidateBinaryTreeNodes_Approach3().validateBinaryTreeNodes(4, [1, -1, 3, -1], [2, 3, -1, -1]) == False


def test_example3():
    assert Solution1361_ValidateBinaryTreeNodes_Approach3().validateBinaryTreeNodes(2, [1, 0], [-1, -1]) == False
