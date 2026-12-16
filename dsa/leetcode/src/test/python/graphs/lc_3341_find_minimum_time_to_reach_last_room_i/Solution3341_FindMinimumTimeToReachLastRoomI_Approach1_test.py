import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_3341_find_minimum_time_to_reach_last_room_i/python'))

import pytest

from Solution3341_FindMinimumTimeToReachLastRoomI_Approach1 import Solution3341_FindMinimumTimeToReachLastRoomI_Approach1


def test_example1():
    assert Solution3341_FindMinimumTimeToReachLastRoomI_Approach1().minTimeToReach([[0, 4], [4, 4]]) == 6


def test_example2():
    assert Solution3341_FindMinimumTimeToReachLastRoomI_Approach1().minTimeToReach([[0, 0, 0], [0, 0, 0]]) == 3


def test_example3():
    assert Solution3341_FindMinimumTimeToReachLastRoomI_Approach1().minTimeToReach([[0, 1], [1, 2]]) == 3
