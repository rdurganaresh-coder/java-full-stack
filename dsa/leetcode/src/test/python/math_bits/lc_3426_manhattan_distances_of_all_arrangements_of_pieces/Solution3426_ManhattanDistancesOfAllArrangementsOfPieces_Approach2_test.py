import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3426_manhattan_distances_of_all_arrangements_of_pieces/python'))

import pytest

from Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2 import Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2


def test_example1():
    assert Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2().distanceSum(2, 2, 2) == 8


def test_example2():
    assert Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2().distanceSum(1, 4, 3) == 20
