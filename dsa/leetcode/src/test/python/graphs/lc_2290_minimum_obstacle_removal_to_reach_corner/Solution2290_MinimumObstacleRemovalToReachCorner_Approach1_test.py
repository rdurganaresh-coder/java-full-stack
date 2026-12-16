import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2290_minimum_obstacle_removal_to_reach_corner/python'))

import pytest

from Solution2290_MinimumObstacleRemovalToReachCorner_Approach1 import Solution2290_MinimumObstacleRemovalToReachCorner_Approach1


def test_example1():
    assert Solution2290_MinimumObstacleRemovalToReachCorner_Approach1().minimumObstacles([[0, 1, 1], [1, 1, 0], [1, 1, 0]]) == 2


def test_example2():
    assert Solution2290_MinimumObstacleRemovalToReachCorner_Approach1().minimumObstacles([[0, 1, 0, 0, 0], [0, 1, 0, 1, 0], [0, 0, 0, 1, 0]]) == 0
