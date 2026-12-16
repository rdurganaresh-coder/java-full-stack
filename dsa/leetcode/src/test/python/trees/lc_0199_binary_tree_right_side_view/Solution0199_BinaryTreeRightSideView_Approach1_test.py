import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0199_binary_tree_right_side_view/python'))

import pytest

from Solution0199_BinaryTreeRightSideView_Approach1 import Solution0199_BinaryTreeRightSideView_Approach1


def test_example1():
    assert Solution0199_BinaryTreeRightSideView_Approach1().rightSideView([1, 2, 3, None, 5, None, 4]) == [1, 3, 4]


def test_example2():
    assert Solution0199_BinaryTreeRightSideView_Approach1().rightSideView([1, 2, 3, 4, None, None, None, 5]) == [1, 3, 4, 5]


def test_example3():
    assert Solution0199_BinaryTreeRightSideView_Approach1().rightSideView([1, None, 3]) == [1, 3]


def test_example4():
    assert Solution0199_BinaryTreeRightSideView_Approach1().rightSideView([]) == []
