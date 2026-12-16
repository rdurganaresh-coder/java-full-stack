import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1340_jump_game_v/python'))

import pytest

from Solution1340_JumpGameV_Approach2 import Solution1340_JumpGameV_Approach2


def test_example1():
    assert Solution1340_JumpGameV_Approach2().maxJumps([6, 4, 14, 6, 8, 13, 9, 7, 10, 6, 12], 2) == 4


def test_example2():
    assert Solution1340_JumpGameV_Approach2().maxJumps([3, 3, 3, 3, 3], 3) == 1


def test_example3():
    assert Solution1340_JumpGameV_Approach2().maxJumps([7, 6, 5, 4, 3, 2, 1], 1) == 7
