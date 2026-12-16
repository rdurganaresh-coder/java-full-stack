import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0865_smallest_subtree_with_all_the_deepest_nodes/python'))

import pytest

from Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2 import Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2


def test_example1():
    assert Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2().subtreeWithAllDeepest([3, 5, 1, 6, 2, 0, 8, None, None, 7, 4]) == [2, 7, 4]


def test_example2():
    assert Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2().subtreeWithAllDeepest([1]) == [1]


def test_example3():
    assert Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2().subtreeWithAllDeepest([0, 1, 3, None, 2]) == [2]
