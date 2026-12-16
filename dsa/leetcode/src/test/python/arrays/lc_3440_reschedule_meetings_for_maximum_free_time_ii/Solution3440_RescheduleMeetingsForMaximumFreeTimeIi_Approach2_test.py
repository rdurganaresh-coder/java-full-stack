import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3440_reschedule_meetings_for_maximum_free_time_ii/python'))

import pytest

from Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2 import Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2


def test_example1():
    assert Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2().maxFreeTime(5, [1, 3], [2, 5]) == 2


def test_example2():
    assert Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2().maxFreeTime(10, [0, 7, 9], [1, 8, 10]) == 7


def test_example3():
    assert Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2().maxFreeTime(10, [0, 3, 7, 9], [1, 4, 8, 10]) == 6


def test_example4():
    assert Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2().maxFreeTime(5, [0, 1, 2, 3, 4], [1, 2, 3, 4, 5]) == 0
