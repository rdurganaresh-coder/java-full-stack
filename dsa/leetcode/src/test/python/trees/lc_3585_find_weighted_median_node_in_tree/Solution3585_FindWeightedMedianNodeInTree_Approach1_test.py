import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3585_find_weighted_median_node_in_tree/python'))

import pytest

from Solution3585_FindWeightedMedianNodeInTree_Approach1 import Solution3585_FindWeightedMedianNodeInTree_Approach1


def test_example1():
    assert Solution3585_FindWeightedMedianNodeInTree_Approach1().findMedian(2, [[0, 1, 7]], [[1, 0], [0, 1]]) == [0, 1]


def test_example2():
    assert Solution3585_FindWeightedMedianNodeInTree_Approach1().findMedian(3, [[0, 1, 2], [2, 0, 4]], [[0, 1], [2, 0], [1, 2]]) == [1, 0, 2]


def test_example3():
    assert Solution3585_FindWeightedMedianNodeInTree_Approach1().findMedian(5, [[0, 1, 2], [0, 2, 5], [1, 3, 1], [2, 4, 3]], [[3, 4], [1, 2]]) == [2, 2]
