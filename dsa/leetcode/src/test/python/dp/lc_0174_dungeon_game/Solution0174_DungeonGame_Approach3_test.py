import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0174_dungeon_game/python'))

import pytest

from Solution0174_DungeonGame_Approach3 import Solution0174_DungeonGame_Approach3


def test_example1():
    assert Solution0174_DungeonGame_Approach3().calculateMinimumHP([[-2, -3, 3], [-5, -10, 1], [10, 30, -5]]) == 7


def test_example2():
    assert Solution0174_DungeonGame_Approach3().calculateMinimumHP([[0]]) == 1
