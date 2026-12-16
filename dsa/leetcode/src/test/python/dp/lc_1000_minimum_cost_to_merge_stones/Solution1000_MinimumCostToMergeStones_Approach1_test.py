import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1000_minimum_cost_to_merge_stones/python'))

import pytest

from Solution1000_MinimumCostToMergeStones_Approach1 import Solution1000_MinimumCostToMergeStones_Approach1


def test_example1():
    assert Solution1000_MinimumCostToMergeStones_Approach1().mergeStones([3, 2, 4, 1], 2) == 20


def test_example2():
    assert Solution1000_MinimumCostToMergeStones_Approach1().mergeStones([3, 2, 4, 1], 3) == -1


def test_example3():
    assert Solution1000_MinimumCostToMergeStones_Approach1().mergeStones([3, 5, 1, 2, 6], 3) == 25
