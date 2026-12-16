import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3274_check_if_two_chessboard_squares_have_the_same_color/python'))

import pytest

from Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2 import Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2


def test_example1():
    assert Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2().checkTwoChessboards('a1', 'c3') == True


def test_example2():
    assert Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2().checkTwoChessboards('a1', 'h3') == False
