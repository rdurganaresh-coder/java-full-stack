import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1882_process_tasks_using_servers/python'))

import pytest

from Solution1882_ProcessTasksUsingServers_Approach3 import Solution1882_ProcessTasksUsingServers_Approach3


def test_example1():
    assert Solution1882_ProcessTasksUsingServers_Approach3().assignTasks([3, 3, 2], [1, 2, 3, 2, 1, 2]) == [2, 2, 0, 2, 1, 2]


def test_example2():
    assert Solution1882_ProcessTasksUsingServers_Approach3().assignTasks([5, 1, 4, 3, 2], [2, 1, 2, 4, 5, 2, 1]) == [1, 4, 1, 4, 1, 3, 2]
