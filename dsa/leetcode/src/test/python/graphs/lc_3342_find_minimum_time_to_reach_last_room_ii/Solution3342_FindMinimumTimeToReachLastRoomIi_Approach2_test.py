import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_3342_find_minimum_time_to_reach_last_room_ii/python'))

import pytest

from Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2 import Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2


def test_example1():
    assert Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2().minTimeToReach([[0, 4], [4, 4]]) == 7


def test_example2():
    assert Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2().minTimeToReach([[0, 0, 0, 0], [0, 0, 0, 0]]) == 6


def test_example3():
    assert Solution3342_FindMinimumTimeToReachLastRoomIi_Approach2().minTimeToReach([[0, 1], [1, 2]]) == 4
