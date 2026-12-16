import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1937_maximum_number_of_points_with_cost/python'))

import pytest

from Solution1937_MaximumNumberOfPointsWithCost_Approach2 import Solution1937_MaximumNumberOfPointsWithCost_Approach2


def test_example1():
    assert Solution1937_MaximumNumberOfPointsWithCost_Approach2().maxPoints([[1, 2, 3], [1, 5, 1], [3, 1, 1]]) == 9


def test_example2():
    assert Solution1937_MaximumNumberOfPointsWithCost_Approach2().maxPoints([[1, 5], [2, 3], [4, 2]]) == 11
