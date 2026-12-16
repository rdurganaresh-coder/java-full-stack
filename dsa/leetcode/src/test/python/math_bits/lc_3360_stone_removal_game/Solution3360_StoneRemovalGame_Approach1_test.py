import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3360_stone_removal_game/python'))

import pytest

from Solution3360_StoneRemovalGame_Approach1 import Solution3360_StoneRemovalGame_Approach1


def test_example1():
    assert Solution3360_StoneRemovalGame_Approach1().canAliceWin(12) == True


def test_example2():
    assert Solution3360_StoneRemovalGame_Approach1().canAliceWin(1) == False
