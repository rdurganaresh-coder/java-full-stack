import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0840_magic_squares_in_grid/python'))

import pytest

from Solution0840_MagicSquaresInGrid_Approach1 import Solution0840_MagicSquaresInGrid_Approach1


def test_example1():
    assert Solution0840_MagicSquaresInGrid_Approach1().numMagicSquaresInside([[4, 3, 8, 4], [9, 5, 1, 9], [2, 7, 6, 2]]) == 1


def test_example2():
    assert Solution0840_MagicSquaresInGrid_Approach1().numMagicSquaresInside([[8]]) == 0
