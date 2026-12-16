import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0045_jump_game_ii/python'))

import pytest

from Solution0045_JumpGameIi_Approach1 import Solution0045_JumpGameIi_Approach1


def test_example1():
    assert Solution0045_JumpGameIi_Approach1().jump([2, 3, 1, 1, 4]) == 2


def test_example2():
    assert Solution0045_JumpGameIi_Approach1().jump([2, 3, 0, 1, 4]) == 2
