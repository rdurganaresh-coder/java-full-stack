import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3127_make_a_square_with_the_same_color/python'))

import pytest

from Solution3127_MakeASquareWithTheSameColor import Solution3127_MakeASquareWithTheSameColor


def test_example1():
    assert Solution3127_MakeASquareWithTheSameColor().canMakeSquare([['B', 'W', 'B'], ['B', 'W', 'W'], ['B', 'W', 'B']]) == True


def test_example2():
    assert Solution3127_MakeASquareWithTheSameColor().canMakeSquare([['B', 'W', 'B'], ['W', 'B', 'W'], ['B', 'W', 'B']]) == False


def test_example3():
    assert Solution3127_MakeASquareWithTheSameColor().canMakeSquare([['B', 'W', 'B'], ['B', 'W', 'W'], ['B', 'W', 'W']]) == True
