import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1563_stone_game_v/python'))

import pytest

from Solution1563_StoneGameV_Approach1 import Solution1563_StoneGameV_Approach1


def test_example1():
    assert Solution1563_StoneGameV_Approach1().stoneGameV([6, 2, 3, 4, 5, 5]) == 18


def test_example2():
    assert Solution1563_StoneGameV_Approach1().stoneGameV([7, 7, 7, 7, 7, 7, 7]) == 28


def test_example3():
    assert Solution1563_StoneGameV_Approach1().stoneGameV([4]) == 0
