import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0794_valid_tic_tac_toe_state/python'))

import pytest

from Solution0794_ValidTicTacToeState import Solution0794_ValidTicTacToeState


def test_example1():
    assert Solution0794_ValidTicTacToeState().validTicTacToe(['O  ', '   ', '   ']) == False


def test_example2():
    assert Solution0794_ValidTicTacToeState().validTicTacToe(['XOX', ' X ', '   ']) == False


def test_example3():
    assert Solution0794_ValidTicTacToeState().validTicTacToe(['XOX', 'O O', 'XOX']) == True
