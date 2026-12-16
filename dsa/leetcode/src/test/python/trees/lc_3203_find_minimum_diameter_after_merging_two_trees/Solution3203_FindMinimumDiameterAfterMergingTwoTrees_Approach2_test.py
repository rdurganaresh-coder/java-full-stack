import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3203_find_minimum_diameter_after_merging_two_trees/python'))

import pytest

from Solution3203_FindMinimumDiameterAfterMergingTwoTrees_Approach2 import Solution3203_FindMinimumDiameterAfterMergingTwoTrees_Approach2


def test_example1():
    assert Solution3203_FindMinimumDiameterAfterMergingTwoTrees_Approach2().minimumDiameterAfterMerge([[0, 1], [0, 2], [0, 3]], [[0, 1]]) == 3


def test_example2():
    assert Solution3203_FindMinimumDiameterAfterMergingTwoTrees_Approach2().minimumDiameterAfterMerge([[0, 1], [0, 2], [0, 3], [2, 4], [2, 5], [3, 6], [2, 7]], [[0, 1], [0, 2], [0, 3], [2, 4], [2, 5], [3, 6], [2, 7]]) == 5
