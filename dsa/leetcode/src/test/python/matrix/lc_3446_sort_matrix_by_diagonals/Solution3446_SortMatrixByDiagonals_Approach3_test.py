import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3446_sort_matrix_by_diagonals/python'))

import pytest

from Solution3446_SortMatrixByDiagonals_Approach3 import Solution3446_SortMatrixByDiagonals_Approach3


def test_example1():
    assert Solution3446_SortMatrixByDiagonals_Approach3().sortMatrix([[1, 7, 3], [9, 8, 2], [4, 5, 6]]) == [[8, 2, 3], [9, 6, 7], [4, 5, 1]]


def test_example2():
    assert Solution3446_SortMatrixByDiagonals_Approach3().sortMatrix([[0, 1], [1, 2]]) == [[2, 1], [1, 0]]


def test_example3():
    assert Solution3446_SortMatrixByDiagonals_Approach3().sortMatrix([[1]]) == [[1]]
