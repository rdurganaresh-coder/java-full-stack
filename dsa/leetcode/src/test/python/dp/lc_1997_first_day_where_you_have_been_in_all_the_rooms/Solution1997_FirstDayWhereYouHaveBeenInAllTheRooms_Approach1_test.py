import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1997_first_day_where_you_have_been_in_all_the_rooms/python'))

import pytest

from Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1 import Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1


def test_example1():
    assert Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1().firstDayBeenInAllRooms([0, 0]) == 2


def test_example2():
    assert Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1().firstDayBeenInAllRooms([0, 0, 2]) == 6


def test_example3():
    assert Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1().firstDayBeenInAllRooms([0, 1, 2, 0]) == 6
