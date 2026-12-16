import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0419_battleships_in_a_board/python'))

import pytest

from Solution0419_BattleshipsInABoard import Solution0419_BattleshipsInABoard


def test_example1():
    assert Solution0419_BattleshipsInABoard().countBattleships([['X', '.', '.', 'X'], ['.', '.', '.', 'X'], ['.', '.', '.', 'X']]) == 2


def test_example2():
    assert Solution0419_BattleshipsInABoard().countBattleships([['.']]) == 0
