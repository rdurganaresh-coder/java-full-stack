import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1345_jump_game_iv/python'))

import pytest

from Solution1345_JumpGameIv_Approach3 import Solution1345_JumpGameIv_Approach3


def test_example1():
    assert Solution1345_JumpGameIv_Approach3().minJumps([100, -23, -23, 404, 100, 23, 23, 23, 3, 404]) == 3


def test_example2():
    assert Solution1345_JumpGameIv_Approach3().minJumps([7]) == 0


def test_example3():
    assert Solution1345_JumpGameIv_Approach3().minJumps([7, 6, 9, 6, 9, 6, 9, 7]) == 1
