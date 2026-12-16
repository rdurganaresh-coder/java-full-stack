import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1240_tiling_a_rectangle_with_the_fewest_squares/python'))

import pytest

from Solution1240_TilingARectangleWithTheFewestSquares import Solution1240_TilingARectangleWithTheFewestSquares


def test_example1():
    assert Solution1240_TilingARectangleWithTheFewestSquares().tilingRectangle(2, 3) == 3


def test_example2():
    assert Solution1240_TilingARectangleWithTheFewestSquares().tilingRectangle(5, 8) == 5


def test_example3():
    assert Solution1240_TilingARectangleWithTheFewestSquares().tilingRectangle(11, 13) == 6
