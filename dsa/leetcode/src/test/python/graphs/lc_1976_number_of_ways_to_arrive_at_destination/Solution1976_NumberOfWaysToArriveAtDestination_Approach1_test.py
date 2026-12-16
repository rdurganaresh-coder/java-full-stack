import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1976_number_of_ways_to_arrive_at_destination/python'))

import pytest

from Solution1976_NumberOfWaysToArriveAtDestination_Approach1 import Solution1976_NumberOfWaysToArriveAtDestination_Approach1


def test_example1():
    assert Solution1976_NumberOfWaysToArriveAtDestination_Approach1().countPaths(7, [[0, 6, 7], [0, 1, 2], [1, 2, 3], [1, 3, 3], [6, 3, 3], [3, 5, 1], [6, 5, 1], [2, 5, 1], [0, 4, 5], [4, 6, 2]]) == 4


def test_example2():
    assert Solution1976_NumberOfWaysToArriveAtDestination_Approach1().countPaths(2, [[1, 0, 10]]) == 1
