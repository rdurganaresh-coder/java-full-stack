import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2503_maximum_number_of_points_from_grid_queries/python'))

import pytest

from Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2 import Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2


def test_example1():
    assert Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2().maxPoints([[1, 2, 3], [2, 5, 7], [3, 5, 1]], [5, 6, 2]) == [5, 8, 1]


def test_example2():
    assert Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2().maxPoints([[5, 2, 1], [1, 1, 2]], [3]) == [0]
