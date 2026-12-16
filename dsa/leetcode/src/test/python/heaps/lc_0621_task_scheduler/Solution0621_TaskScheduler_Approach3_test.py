import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0621_task_scheduler/python'))

import pytest

from Solution0621_TaskScheduler_Approach3 import Solution0621_TaskScheduler_Approach3


def test_example1():
    assert Solution0621_TaskScheduler_Approach3().leastInterval(['A', 'A', 'A', 'B', 'B', 'B'], 2) == 8


def test_example2():
    assert Solution0621_TaskScheduler_Approach3().leastInterval(['A', 'C', 'A', 'B', 'D', 'B'], 1) == 6


def test_example3():
    assert Solution0621_TaskScheduler_Approach3().leastInterval(['A', 'A', 'A', 'B', 'B', 'B'], 3) == 10
