import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid/python'))

import pytest

from Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3 import Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3


def test_example1():
    assert Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3().minCost([[1, 1, 1, 1], [2, 2, 2, 2], [1, 1, 1, 1], [2, 2, 2, 2]]) == 3


def test_example2():
    assert Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3().minCost([[1, 1, 3], [3, 2, 2], [1, 1, 4]]) == 0


def test_example3():
    assert Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3().minCost([[1, 2], [4, 3]]) == 1
