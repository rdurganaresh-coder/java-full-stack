import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1872_stone_game_viii/python'))

import pytest

from Solution1872_StoneGameViii_Approach2 import Solution1872_StoneGameViii_Approach2


def test_example1():
    assert Solution1872_StoneGameViii_Approach2().stoneGameVIII([-1, 2, -3, 4, -5]) == 5


def test_example2():
    assert Solution1872_StoneGameViii_Approach2().stoneGameVIII([7, -6, 5, 10, 5, -2, -6]) == 13


def test_example3():
    assert Solution1872_StoneGameViii_Approach2().stoneGameVIII([-10, -12]) == -22
