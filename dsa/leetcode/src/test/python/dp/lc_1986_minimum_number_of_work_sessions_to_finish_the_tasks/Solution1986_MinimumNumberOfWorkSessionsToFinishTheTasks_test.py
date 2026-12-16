import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1986_minimum_number_of_work_sessions_to_finish_the_tasks/python'))

import pytest

from Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks import Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks


def test_example1():
    assert Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks().minSessions([1, 2, 3], 3) == 2


def test_example2():
    assert Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks().minSessions([3, 1, 3, 1, 1], 8) == 2


def test_example3():
    assert Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks().minSessions([1, 2, 3, 4, 5], 15) == 1
