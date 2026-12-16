import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1266_minimum_time_visiting_all_points/python'))

import pytest

from Solution1266_MinimumTimeVisitingAllPoints_Approach1 import Solution1266_MinimumTimeVisitingAllPoints_Approach1


def test_example1():
    assert Solution1266_MinimumTimeVisitingAllPoints_Approach1().minTimeToVisitAllPoints([[1, 1], [3, 4], [-1, 0]]) == 7


def test_example2():
    assert Solution1266_MinimumTimeVisitingAllPoints_Approach1().minTimeToVisitAllPoints([[3, 2], [-2, 2]]) == 5
