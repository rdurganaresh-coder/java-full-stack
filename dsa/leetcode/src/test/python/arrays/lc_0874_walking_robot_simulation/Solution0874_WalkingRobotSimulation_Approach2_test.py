import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0874_walking_robot_simulation/python'))

import pytest

from Solution0874_WalkingRobotSimulation_Approach2 import Solution0874_WalkingRobotSimulation_Approach2


def test_example1():
    assert Solution0874_WalkingRobotSimulation_Approach2().robotSim([4, -1, 3], []) == 25


def test_example2():
    assert Solution0874_WalkingRobotSimulation_Approach2().robotSim([4, -1, 4, -2, 4], [[2, 4]]) == 65


def test_example3():
    assert Solution0874_WalkingRobotSimulation_Approach2().robotSim([6, -1, -1, 6], [[0, 0]]) == 36
