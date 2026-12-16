import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0971_flip_binary_tree_to_match_preorder_traversal/python'))

import pytest

from Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1 import Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1


def test_example1():
    assert sorted(map(repr, Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1().flipMatchVoyage([1, 2], [2, 1]))) == sorted(map(repr, [-1]))


def test_example2():
    assert sorted(map(repr, Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1().flipMatchVoyage([1, 2, 3], [1, 3, 2]))) == sorted(map(repr, [1]))


def test_example3():
    assert sorted(map(repr, Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1().flipMatchVoyage([1, 2, 3], [1, 2, 3]))) == sorted(map(repr, []))
