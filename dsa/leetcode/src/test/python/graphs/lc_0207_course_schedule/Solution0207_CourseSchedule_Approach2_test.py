import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0207_course_schedule/python'))

import pytest

from Solution0207_CourseSchedule_Approach2 import Solution0207_CourseSchedule_Approach2


def test_example1():
    assert Solution0207_CourseSchedule_Approach2().canFinish(2, [[1, 0]]) == True


def test_example2():
    assert Solution0207_CourseSchedule_Approach2().canFinish(2, [[1, 0], [0, 1]]) == False
