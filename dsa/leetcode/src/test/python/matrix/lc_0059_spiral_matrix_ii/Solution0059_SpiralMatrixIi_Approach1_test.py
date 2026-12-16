import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0059_spiral_matrix_ii/python'))

import pytest

from Solution0059_SpiralMatrixIi_Approach1 import Solution0059_SpiralMatrixIi_Approach1


def test_example1():
    assert Solution0059_SpiralMatrixIi_Approach1().generateMatrix(3) == [[1, 2, 3], [8, 9, 4], [7, 6, 5]]


def test_example2():
    assert Solution0059_SpiralMatrixIi_Approach1().generateMatrix(1) == [[1]]
