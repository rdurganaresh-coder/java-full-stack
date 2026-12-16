import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2402_meeting_rooms_iii/python'))

import pytest

from Solution2402_MeetingRoomsIii_Approach1 import Solution2402_MeetingRoomsIii_Approach1


def test_example1():
    assert Solution2402_MeetingRoomsIii_Approach1().mostBooked(2, [[0, 10], [1, 5], [2, 7], [3, 4]]) == 0


def test_example2():
    assert Solution2402_MeetingRoomsIii_Approach1().mostBooked(3, [[1, 20], [2, 10], [3, 5], [4, 9], [6, 8]]) == 1
