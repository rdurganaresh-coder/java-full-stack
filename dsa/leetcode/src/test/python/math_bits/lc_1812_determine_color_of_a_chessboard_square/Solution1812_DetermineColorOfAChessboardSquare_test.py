import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1812_determine_color_of_a_chessboard_square/python'))

import pytest

from Solution1812_DetermineColorOfAChessboardSquare import Solution1812_DetermineColorOfAChessboardSquare


def test_example1():
    assert Solution1812_DetermineColorOfAChessboardSquare().squareIsWhite('a1') == False


def test_example2():
    assert Solution1812_DetermineColorOfAChessboardSquare().squareIsWhite('h3') == True


def test_example3():
    assert Solution1812_DetermineColorOfAChessboardSquare().squareIsWhite('c7') == False
