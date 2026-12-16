import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1970_last_day_where_you_can_still_cross/python'))

import pytest

from Solution1970_LastDayWhereYouCanStillCross_Approach2 import Solution1970_LastDayWhereYouCanStillCross_Approach2


def test_example1():
    assert Solution1970_LastDayWhereYouCanStillCross_Approach2().latestDayToCross(2, 2, [[1, 1], [2, 1], [1, 2], [2, 2]]) == 2


def test_example2():
    assert Solution1970_LastDayWhereYouCanStillCross_Approach2().latestDayToCross(2, 2, [[1, 1], [1, 2], [2, 1], [2, 2]]) == 1


def test_example3():
    assert Solution1970_LastDayWhereYouCanStillCross_Approach2().latestDayToCross(3, 3, [[1, 2], [2, 1], [3, 3], [2, 2], [1, 1], [1, 3], [2, 3], [3, 2], [3, 1]]) == 3
