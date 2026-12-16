import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2589_minimum_time_to_complete_all_tasks/python'))

import pytest

from Solution2589_MinimumTimeToCompleteAllTasks import Solution2589_MinimumTimeToCompleteAllTasks


def test_example1():
    assert Solution2589_MinimumTimeToCompleteAllTasks().findMinimumTime([[2, 3, 1], [4, 5, 1], [1, 5, 2]]) == 2


def test_example2():
    assert Solution2589_MinimumTimeToCompleteAllTasks().findMinimumTime([[1, 3, 2], [2, 5, 3], [5, 6, 2]]) == 4
