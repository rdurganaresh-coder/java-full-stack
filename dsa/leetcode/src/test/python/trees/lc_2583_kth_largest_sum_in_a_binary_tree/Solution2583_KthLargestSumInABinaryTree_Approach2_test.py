import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2583_kth_largest_sum_in_a_binary_tree/python'))

import pytest

from Solution2583_KthLargestSumInABinaryTree_Approach2 import Solution2583_KthLargestSumInABinaryTree_Approach2


def test_example1():
    assert Solution2583_KthLargestSumInABinaryTree_Approach2().kthLargestLevelSum([5, 8, 9, 2, 1, 3, 7, 4, 6], 2) == 13


def test_example2():
    assert Solution2583_KthLargestSumInABinaryTree_Approach2().kthLargestLevelSum([1, 2, None, 3], 1) == 3
