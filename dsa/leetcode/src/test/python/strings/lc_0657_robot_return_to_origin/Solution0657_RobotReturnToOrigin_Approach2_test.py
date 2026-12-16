import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0657_robot_return_to_origin/python'))

import pytest

from Solution0657_RobotReturnToOrigin_Approach2 import Solution0657_RobotReturnToOrigin_Approach2


def test_example1():
    assert Solution0657_RobotReturnToOrigin_Approach2().judgeCircle('UD') == True


def test_example2():
    assert Solution0657_RobotReturnToOrigin_Approach2().judgeCircle('LL') == False
