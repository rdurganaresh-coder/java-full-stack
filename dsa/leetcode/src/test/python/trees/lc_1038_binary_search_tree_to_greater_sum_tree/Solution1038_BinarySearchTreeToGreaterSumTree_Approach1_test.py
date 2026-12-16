import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1038_binary_search_tree_to_greater_sum_tree/python'))

import pytest

from Solution1038_BinarySearchTreeToGreaterSumTree_Approach1 import Solution1038_BinarySearchTreeToGreaterSumTree_Approach1


def test_example1():
    assert Solution1038_BinarySearchTreeToGreaterSumTree_Approach1().bstToGst([4, 1, 6, 0, 2, 5, 7, None, None, None, 3, None, None, None, 8]) == [30, 36, 21, 36, 35, 26, 15, None, None, None, 33, None, None, None, 8]


def test_example2():
    assert Solution1038_BinarySearchTreeToGreaterSumTree_Approach1().bstToGst([0, None, 1]) == [1, None, 1]
