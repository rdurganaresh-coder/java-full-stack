import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3439_reschedule_meetings_for_maximum_free_time_i/python'))

import pytest

from Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2 import Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2


def test_example1():
    assert Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2().maxFreeTime(5, 1, [1, 3], [2, 5]) == 2


def test_example2():
    assert Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2().maxFreeTime(10, 1, [0, 2, 9], [1, 4, 10]) == 6


def test_example3():
    assert Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach2().maxFreeTime(5, 2, [0, 1, 2, 3, 4], [1, 2, 3, 4, 5]) == 0
