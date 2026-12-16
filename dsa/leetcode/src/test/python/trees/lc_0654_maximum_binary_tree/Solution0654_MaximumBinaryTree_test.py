import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0654_maximum_binary_tree/python'))

import pytest

from Solution0654_MaximumBinaryTree import Solution0654_MaximumBinaryTree


def test_example1():
    assert Solution0654_MaximumBinaryTree().constructMaximumBinaryTree([3, 2, 1, 6, 0, 5]) == [6, 3, 5, None, 2, 0, None, None, 1]


def test_example2():
    assert Solution0654_MaximumBinaryTree().constructMaximumBinaryTree([3, 2, 1]) == [3, None, 2, None, 1]
