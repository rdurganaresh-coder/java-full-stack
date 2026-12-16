import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3222_find_the_winning_player_in_coin_game/python'))

import pytest

from Solution3222_FindTheWinningPlayerInCoinGame import Solution3222_FindTheWinningPlayerInCoinGame


def test_example1():
    assert Solution3222_FindTheWinningPlayerInCoinGame().winningPlayer(2, 7) == 'Alice'


def test_example2():
    assert Solution3222_FindTheWinningPlayerInCoinGame().winningPlayer(4, 11) == 'Bob'
