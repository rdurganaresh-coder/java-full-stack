import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1916_count_ways_to_build_rooms_in_an_ant_colony/python'))

import pytest

from Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2 import Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2


def test_example1():
    assert Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2().waysToBuildRooms([-1, 0, 1]) == 1


def test_example2():
    assert Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2().waysToBuildRooms([-1, 0, 0, 1, 2]) == 6
