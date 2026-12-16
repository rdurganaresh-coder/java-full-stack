import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2940_find_building_where_alice_and_bob_can_meet/python'))

import pytest

from Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1 import Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1


def test_example1():
    assert Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1().leftmostBuildingQueries([6, 4, 8, 5, 2, 7], [[0, 1], [0, 3], [2, 4], [3, 4], [2, 2]]) == [2, 5, -1, 5, 2]


def test_example2():
    assert Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1().leftmostBuildingQueries([5, 3, 8, 2, 6, 1, 4, 6], [[0, 7], [3, 5], [5, 2], [3, 0], [1, 6]]) == [7, 6, -1, 4, 6]
