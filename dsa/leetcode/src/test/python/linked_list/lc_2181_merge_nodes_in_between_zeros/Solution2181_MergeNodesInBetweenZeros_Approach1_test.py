import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/linked_list/lc_2181_merge_nodes_in_between_zeros/python'))

import pytest

from Solution2181_MergeNodesInBetweenZeros_Approach1 import Solution2181_MergeNodesInBetweenZeros_Approach1


def test_example1():
    assert Solution2181_MergeNodesInBetweenZeros_Approach1().mergeNodes([0, 3, 1, 0, 4, 5, 2, 0]) == [4, 11]


def test_example2():
    assert Solution2181_MergeNodesInBetweenZeros_Approach1().mergeNodes([0, 1, 0, 3, 0, 2, 2, 0]) == [1, 3, 4]
