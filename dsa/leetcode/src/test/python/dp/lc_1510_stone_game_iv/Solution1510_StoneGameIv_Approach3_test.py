import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1510_stone_game_iv/python'))

import pytest

from Solution1510_StoneGameIv_Approach3 import Solution1510_StoneGameIv_Approach3


def test_example1():
    assert Solution1510_StoneGameIv_Approach3().winnerSquareGame(1) == True


def test_example2():
    assert Solution1510_StoneGameIv_Approach3().winnerSquareGame(2) == False


def test_example3():
    assert Solution1510_StoneGameIv_Approach3().winnerSquareGame(4) == True
