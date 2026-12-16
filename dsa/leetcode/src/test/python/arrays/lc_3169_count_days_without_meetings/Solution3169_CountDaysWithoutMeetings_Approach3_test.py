import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3169_count_days_without_meetings/python'))

import pytest

from Solution3169_CountDaysWithoutMeetings_Approach3 import Solution3169_CountDaysWithoutMeetings_Approach3


def test_example1():
    assert Solution3169_CountDaysWithoutMeetings_Approach3().countDays(10, [[5, 7], [1, 3], [9, 10]]) == 2


def test_example2():
    assert Solution3169_CountDaysWithoutMeetings_Approach3().countDays(5, [[2, 4], [1, 3]]) == 1


def test_example3():
    assert Solution3169_CountDaysWithoutMeetings_Approach3().countDays(6, [[1, 6]]) == 0
