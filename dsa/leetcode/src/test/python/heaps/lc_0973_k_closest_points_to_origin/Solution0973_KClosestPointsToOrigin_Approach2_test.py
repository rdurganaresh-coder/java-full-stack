import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0973_k_closest_points_to_origin/python'))

import pytest

from Solution0973_KClosestPointsToOrigin_Approach2 import Solution0973_KClosestPointsToOrigin_Approach2


def test_example1():
    assert sorted(map(repr, Solution0973_KClosestPointsToOrigin_Approach2().kClosest([[1, 3], [-2, 2]], 1))) == sorted(map(repr, [[-2, 2]]))


def test_example2():
    assert sorted(map(repr, Solution0973_KClosestPointsToOrigin_Approach2().kClosest([[3, 3], [5, -1], [-2, 4]], 2))) == sorted(map(repr, [[3, 3], [-2, 4]]))
