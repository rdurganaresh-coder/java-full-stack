import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1883_minimum_skips_to_arrive_at_meeting_on_time/python'))

import pytest

from Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1 import Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1


def test_example1():
    assert Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1().minSkips([1, 3, 2], 4, 2) == 1


def test_example2():
    assert Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1().minSkips([7, 3, 5, 5], 2, 10) == 2


def test_example3():
    assert Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1().minSkips([7, 3, 5, 5], 1, 10) == -1
