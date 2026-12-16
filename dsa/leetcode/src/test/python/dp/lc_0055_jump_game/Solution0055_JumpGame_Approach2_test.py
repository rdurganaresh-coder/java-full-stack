import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0055_jump_game/python'))

import pytest

from Solution0055_JumpGame_Approach2 import Solution0055_JumpGame_Approach2


def test_example1():
    assert Solution0055_JumpGame_Approach2().canJump([2, 3, 1, 1, 4]) == True


def test_example2():
    assert Solution0055_JumpGame_Approach2().canJump([3, 2, 1, 0, 4]) == False
