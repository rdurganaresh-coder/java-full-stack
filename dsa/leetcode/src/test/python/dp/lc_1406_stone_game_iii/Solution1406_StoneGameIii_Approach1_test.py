import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1406_stone_game_iii/python'))

import pytest

from Solution1406_StoneGameIii_Approach1 import Solution1406_StoneGameIii_Approach1


def test_example1():
    assert Solution1406_StoneGameIii_Approach1().stoneGameIII([1, 2, 3, 7]) == 'Bob'


def test_example2():
    assert Solution1406_StoneGameIii_Approach1().stoneGameIII([1, 2, 3, -9]) == 'Alice'


def test_example3():
    assert Solution1406_StoneGameIii_Approach1().stoneGameIII([1, 2, 3, 6]) == 'Tie'
