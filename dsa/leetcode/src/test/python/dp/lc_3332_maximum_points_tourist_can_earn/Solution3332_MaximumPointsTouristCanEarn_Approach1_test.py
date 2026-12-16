import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3332_maximum_points_tourist_can_earn/python'))

import pytest

from Solution3332_MaximumPointsTouristCanEarn_Approach1 import Solution3332_MaximumPointsTouristCanEarn_Approach1


def test_example1():
    assert Solution3332_MaximumPointsTouristCanEarn_Approach1().maxScore(2, 1, [[2, 3]], [[0, 2], [1, 0]]) == 3


def test_example2():
    assert Solution3332_MaximumPointsTouristCanEarn_Approach1().maxScore(3, 2, [[3, 4, 2], [2, 1, 2]], [[0, 2, 1], [2, 0, 4], [3, 2, 0]]) == 8
