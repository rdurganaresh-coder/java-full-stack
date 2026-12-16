import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1617_count_subtrees_with_max_distance_between_cities/python'))

import pytest

from Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1 import Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1


def test_example1():
    assert Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1().countSubgraphsForEachDiameter(4, [[1, 2], [2, 3], [2, 4]]) == [3, 4, 0]


def test_example2():
    assert Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1().countSubgraphsForEachDiameter(2, [[1, 2]]) == [1]


def test_example3():
    assert Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1().countSubgraphsForEachDiameter(3, [[1, 2], [2, 3]]) == [2, 1]
