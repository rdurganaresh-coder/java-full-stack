import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0814_binary_tree_pruning/python'))

import pytest

from Solution0814_BinaryTreePruning_Approach1 import Solution0814_BinaryTreePruning_Approach1


def test_example1():
    assert Solution0814_BinaryTreePruning_Approach1().pruneTree([1, None, 0, 0, 1]) == [1, None, 0, None, 1]


def test_example2():
    assert Solution0814_BinaryTreePruning_Approach1().pruneTree([1, 0, 1, 0, 0, 0, 1]) == [1, None, 1, None, 1]


def test_example3():
    assert Solution0814_BinaryTreePruning_Approach1().pruneTree([1, 1, 0, 1, 1, 0, 1, 0]) == [1, 1, 0, 1, 1, None, 1]
