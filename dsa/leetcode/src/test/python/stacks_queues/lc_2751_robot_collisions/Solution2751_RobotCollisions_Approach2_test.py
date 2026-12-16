import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2751_robot_collisions/python'))

import pytest

from Solution2751_RobotCollisions_Approach2 import Solution2751_RobotCollisions_Approach2


def test_example1():
    assert Solution2751_RobotCollisions_Approach2().survivedRobotsHealths([5, 4, 3, 2, 1], [2, 17, 9, 15, 10], 'RRRRR') == [2, 17, 9, 15, 10]


def test_example2():
    assert Solution2751_RobotCollisions_Approach2().survivedRobotsHealths([3, 5, 2, 6], [10, 10, 15, 12], 'RLRL') == [14]


def test_example3():
    assert Solution2751_RobotCollisions_Approach2().survivedRobotsHealths([1, 2, 5, 6], [10, 10, 11, 11], 'RLRL') == []
