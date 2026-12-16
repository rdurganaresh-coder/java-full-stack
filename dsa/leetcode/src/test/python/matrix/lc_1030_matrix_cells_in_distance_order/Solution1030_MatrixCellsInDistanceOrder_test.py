import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1030_matrix_cells_in_distance_order/python'))

import pytest

from Solution1030_MatrixCellsInDistanceOrder import Solution1030_MatrixCellsInDistanceOrder


def test_example1():
    assert sorted(map(repr, Solution1030_MatrixCellsInDistanceOrder().allCellsDistOrder(1, 2, 0, 0))) == sorted(map(repr, [[0, 0], [0, 1]]))


def test_example2():
    assert sorted(map(repr, Solution1030_MatrixCellsInDistanceOrder().allCellsDistOrder(2, 2, 0, 1))) == sorted(map(repr, [[0, 1], [0, 0], [1, 1], [1, 0]]))


def test_example3():
    assert sorted(map(repr, Solution1030_MatrixCellsInDistanceOrder().allCellsDistOrder(2, 3, 1, 2))) == sorted(map(repr, [[1, 2], [0, 2], [1, 1], [0, 1], [1, 0], [0, 0]]))
