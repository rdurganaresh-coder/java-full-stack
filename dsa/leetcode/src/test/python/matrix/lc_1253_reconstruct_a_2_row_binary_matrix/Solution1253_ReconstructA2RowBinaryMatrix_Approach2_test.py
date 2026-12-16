import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1253_reconstruct_a_2_row_binary_matrix/python'))

import pytest

from Solution1253_ReconstructA2RowBinaryMatrix_Approach2 import Solution1253_ReconstructA2RowBinaryMatrix_Approach2


def test_example1():
    assert Solution1253_ReconstructA2RowBinaryMatrix_Approach2().reconstructMatrix(2, 1, [1, 1, 1]) == [[1, 1, 0], [0, 0, 1]]


def test_example2():
    assert Solution1253_ReconstructA2RowBinaryMatrix_Approach2().reconstructMatrix(2, 3, [2, 2, 1, 1]) == []


def test_example3():
    assert Solution1253_ReconstructA2RowBinaryMatrix_Approach2().reconstructMatrix(5, 5, [2, 1, 2, 0, 1, 0, 1, 2, 0, 1]) == [[1, 1, 1, 0, 1, 0, 0, 1, 0, 0], [1, 0, 1, 0, 0, 0, 1, 1, 0, 1]]
