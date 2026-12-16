import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2304_minimum_path_cost_in_a_grid/python'))

import pytest

from Solution2304_MinimumPathCostInAGrid import Solution2304_MinimumPathCostInAGrid


def test_example1():
    assert Solution2304_MinimumPathCostInAGrid().minPathCost([[5, 3], [4, 0], [2, 1]], [[9, 8], [1, 5], [10, 12], [18, 6], [2, 4], [14, 3]]) == 17


def test_example2():
    assert Solution2304_MinimumPathCostInAGrid().minPathCost([[5, 1, 2], [4, 0, 3]], [[12, 10, 15], [20, 23, 8], [21, 7, 1], [8, 1, 13], [9, 10, 25], [5, 3, 2]]) == 6
