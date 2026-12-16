import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1572_matrix_diagonal_sum/python'))

import pytest

from Solution1572_MatrixDiagonalSum_Approach3 import Solution1572_MatrixDiagonalSum_Approach3


def test_example1():
    assert Solution1572_MatrixDiagonalSum_Approach3().diagonalSum([[5]]) == 5
