import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2365_task_scheduler_ii/python'))

import pytest

from Solution2365_TaskSchedulerIi import Solution2365_TaskSchedulerIi


def test_example1():
    assert Solution2365_TaskSchedulerIi().taskSchedulerII([1, 2, 1, 2, 3, 1], 3) == 9


def test_example2():
    assert Solution2365_TaskSchedulerIi().taskSchedulerII([5, 8, 8, 5], 2) == 6
