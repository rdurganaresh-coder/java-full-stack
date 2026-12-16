import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1275_find_winner_on_a_tic_tac_toe_game/python'))

import pytest

from Solution1275_FindWinnerOnATicTacToeGame import Solution1275_FindWinnerOnATicTacToeGame


def test_example1():
    assert Solution1275_FindWinnerOnATicTacToeGame().tictactoe([[0, 0], [2, 0], [1, 1], [2, 1], [2, 2]]) == 'A'


def test_example2():
    assert Solution1275_FindWinnerOnATicTacToeGame().tictactoe([[0, 0], [1, 1], [0, 1], [0, 2], [1, 0], [2, 0]]) == 'B'


def test_example3():
    assert Solution1275_FindWinnerOnATicTacToeGame().tictactoe([[0, 0], [1, 1], [2, 0], [1, 0], [1, 2], [2, 1], [0, 1], [0, 2], [2, 2]]) == 'Draw'
