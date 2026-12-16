import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0877_stone_game/python'))

import pytest

from Solution0877_StoneGame_Approach1 import Solution0877_StoneGame_Approach1


def test_example1():
    assert Solution0877_StoneGame_Approach1().stoneGame([5, 3, 4, 5]) == True


def test_example2():
    assert Solution0877_StoneGame_Approach1().stoneGame([3, 7, 2, 3]) == True
