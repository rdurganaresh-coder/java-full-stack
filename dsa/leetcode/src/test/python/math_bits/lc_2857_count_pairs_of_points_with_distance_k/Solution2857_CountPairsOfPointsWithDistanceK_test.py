import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2857_count_pairs_of_points_with_distance_k/python'))

import pytest

from Solution2857_CountPairsOfPointsWithDistanceK import Solution2857_CountPairsOfPointsWithDistanceK


def test_example1():
    assert Solution2857_CountPairsOfPointsWithDistanceK().countPairs([[1, 2], [4, 2], [1, 3], [5, 2]], 5) == 2


def test_example2():
    assert Solution2857_CountPairsOfPointsWithDistanceK().countPairs([[1, 3], [1, 3], [1, 3], [1, 3], [1, 3]], 0) == 10
