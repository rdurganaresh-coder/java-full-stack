import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3464_maximize_the_distance_between_points_on_a_square/python'))

import pytest

from Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1 import Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1


def test_example1():
    assert Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1().maxDistance(2, [[0, 2], [2, 0], [2, 2], [0, 0]], 4) == 2


def test_example2():
    assert Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1().maxDistance(2, [[0, 0], [1, 2], [2, 0], [2, 2], [2, 1]], 4) == 1


def test_example3():
    assert Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1().maxDistance(2, [[0, 0], [0, 1], [0, 2], [1, 2], [2, 0], [2, 2], [2, 1]], 5) == 1
