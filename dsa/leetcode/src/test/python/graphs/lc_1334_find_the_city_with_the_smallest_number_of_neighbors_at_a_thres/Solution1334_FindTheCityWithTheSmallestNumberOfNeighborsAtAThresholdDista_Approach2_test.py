import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1334_find_the_city_with_the_smallest_number_of_neighbors_at_a_thres/python'))

import pytest

from Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2 import Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2


def test_example1():
    assert Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2().findTheCity(4, [[0, 1, 3], [1, 2, 1], [1, 3, 4], [2, 3, 1]], 4) == 3


def test_example2():
    assert Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2().findTheCity(5, [[0, 1, 2], [0, 4, 8], [1, 2, 3], [1, 4, 2], [2, 3, 1], [3, 4, 1]], 2) == 0
