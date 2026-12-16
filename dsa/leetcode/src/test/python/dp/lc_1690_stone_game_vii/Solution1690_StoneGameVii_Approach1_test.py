import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1690_stone_game_vii/python'))

import pytest

from Solution1690_StoneGameVii_Approach1 import Solution1690_StoneGameVii_Approach1


def test_example1():
    assert Solution1690_StoneGameVii_Approach1().stoneGameVII([5, 3, 1, 4, 2]) == 6


def test_example2():
    assert Solution1690_StoneGameVii_Approach1().stoneGameVII([7, 90, 5, 1, 100, 10, 10, 2]) == 122
