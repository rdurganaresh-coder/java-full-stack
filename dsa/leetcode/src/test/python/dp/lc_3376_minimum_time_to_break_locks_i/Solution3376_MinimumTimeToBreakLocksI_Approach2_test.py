import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3376_minimum_time_to_break_locks_i/python'))

import pytest

from Solution3376_MinimumTimeToBreakLocksI_Approach2 import Solution3376_MinimumTimeToBreakLocksI_Approach2


def test_example1():
    assert Solution3376_MinimumTimeToBreakLocksI_Approach2().findMinimumTime([3, 4, 1], 1) == 4


def test_example2():
    assert Solution3376_MinimumTimeToBreakLocksI_Approach2().findMinimumTime([2, 5, 4], 2) == 5
