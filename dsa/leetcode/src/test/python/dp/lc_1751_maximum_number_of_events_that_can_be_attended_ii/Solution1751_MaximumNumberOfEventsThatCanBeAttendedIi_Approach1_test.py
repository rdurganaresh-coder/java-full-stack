import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1751_maximum_number_of_events_that_can_be_attended_ii/python'))

import pytest

from Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1 import Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1


def test_example1():
    assert Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1().maxValue([[1, 2, 4], [3, 4, 3], [2, 3, 1]], 2) == 7


def test_example2():
    assert Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1().maxValue([[1, 2, 4], [3, 4, 3], [2, 3, 10]], 2) == 10


def test_example3():
    assert Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach1().maxValue([[1, 1, 1], [2, 2, 2], [3, 3, 3], [4, 4, 4]], 3) == 9
