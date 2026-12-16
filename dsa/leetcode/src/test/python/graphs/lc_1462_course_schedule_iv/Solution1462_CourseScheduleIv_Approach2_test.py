import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1462_course_schedule_iv/python'))

import pytest

from Solution1462_CourseScheduleIv_Approach2 import Solution1462_CourseScheduleIv_Approach2


def test_example1():
    assert Solution1462_CourseScheduleIv_Approach2().checkIfPrerequisite(2, [[1, 0]], [[0, 1], [1, 0]]) == [False, True]


def test_example2():
    assert Solution1462_CourseScheduleIv_Approach2().checkIfPrerequisite(2, [], [[1, 0], [0, 1]]) == [False, False]


def test_example3():
    assert Solution1462_CourseScheduleIv_Approach2().checkIfPrerequisite(3, [[1, 2], [1, 0], [2, 0]], [[1, 0], [1, 2]]) == [True, True]
