import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0885_spiral_matrix_iii/python'))

import pytest

from Solution0885_SpiralMatrixIii import Solution0885_SpiralMatrixIii


def test_example1():
    assert Solution0885_SpiralMatrixIii().spiralMatrixIII(1, 4, 0, 0) == [[0, 0], [0, 1], [0, 2], [0, 3]]


def test_example2():
    assert Solution0885_SpiralMatrixIii().spiralMatrixIII(5, 6, 1, 4) == [[1, 4], [1, 5], [2, 5], [2, 4], [2, 3], [1, 3], [0, 3], [0, 4], [0, 5], [3, 5], [3, 4], [3, 3], [3, 2], [2, 2], [1, 2], [0, 2], [4, 5], [4, 4], [4, 3], [4, 2], [4, 1], [3, 1], [2, 1], [1, 1], [0, 1], [4, 0], [3, 0], [2, 0], [1, 0], [0, 0]]
