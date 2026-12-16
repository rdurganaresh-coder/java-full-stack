import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0310_minimum_height_trees/python'))

import pytest

from Solution0310_MinimumHeightTrees_Approach1 import Solution0310_MinimumHeightTrees_Approach1


def test_example1():
    assert sorted(map(repr, Solution0310_MinimumHeightTrees_Approach1().findMinHeightTrees(4, [[1, 0], [1, 2], [1, 3]]))) == sorted(map(repr, [1]))


def test_example2():
    assert sorted(map(repr, Solution0310_MinimumHeightTrees_Approach1().findMinHeightTrees(6, [[3, 0], [3, 1], [3, 2], [3, 4], [5, 4]]))) == sorted(map(repr, [3, 4]))
