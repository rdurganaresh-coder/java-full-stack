import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0174_dungeon_game/python'))

import pytest

from Solution0174_DungeonGame_Approach2 import Solution0174_DungeonGame_Approach2


def test_example1():
    assert Solution0174_DungeonGame_Approach2().calculateMinimumHP([[-2, -3, 3], [-5, -10, 1], [10, 30, -5]]) == 7


def test_example2():
    assert Solution0174_DungeonGame_Approach2().calculateMinimumHP([[0]]) == 1
