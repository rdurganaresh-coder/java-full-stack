import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0210_course_schedule_ii/python'))

import pytest

from Solution0210_CourseScheduleIi_Approach1 import Solution0210_CourseScheduleIi_Approach1


def test_example1():
    assert Solution0210_CourseScheduleIi_Approach1().findOrder(2, [[1, 0]]) == [0, 1]


def test_example2():
    assert Solution0210_CourseScheduleIi_Approach1().findOrder(4, [[1, 0], [2, 0], [3, 1], [3, 2]]) == [0, 2, 1, 3]


def test_example3():
    assert Solution0210_CourseScheduleIi_Approach1().findOrder(1, []) == [0]
