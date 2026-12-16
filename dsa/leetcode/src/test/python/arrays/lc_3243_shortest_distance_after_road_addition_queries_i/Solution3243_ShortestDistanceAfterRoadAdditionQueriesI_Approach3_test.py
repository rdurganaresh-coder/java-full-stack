import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3243_shortest_distance_after_road_addition_queries_i/python'))

import pytest

from Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3 import Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3


def test_example1():
    assert Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3().shortestDistanceAfterQueries(5, [[2, 4], [0, 2], [0, 4]]) == [3, 2, 1]


def test_example2():
    assert Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3().shortestDistanceAfterQueries(4, [[0, 3], [0, 2]]) == [1, 1]
