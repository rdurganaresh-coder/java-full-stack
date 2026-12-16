import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1140_stone_game_ii/python'))

import pytest

from Solution1140_StoneGameIi_Approach1 import Solution1140_StoneGameIi_Approach1


def test_example1():
    assert Solution1140_StoneGameIi_Approach1().stoneGameII([2, 7, 9, 4, 4]) == 10


def test_example2():
    assert Solution1140_StoneGameIi_Approach1().stoneGameII([1, 2, 3, 4, 5, 100]) == 104
