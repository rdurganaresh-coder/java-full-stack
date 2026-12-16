import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2071_maximum_number_of_tasks_you_can_assign/python'))

import pytest

from Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2 import Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2


def test_example1():
    assert Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2().maxTaskAssign([3, 2, 1], [0, 3, 3], 1, 1) == 3


def test_example2():
    assert Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2().maxTaskAssign([5, 4], [0, 0, 0], 1, 5) == 1


def test_example3():
    assert Solution2071_MaximumNumberOfTasksYouCanAssign_Approach2().maxTaskAssign([10, 15, 30], [0, 10, 10, 10, 10], 3, 10) == 2
