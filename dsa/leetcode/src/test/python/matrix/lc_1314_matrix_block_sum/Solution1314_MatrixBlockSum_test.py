import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1314_matrix_block_sum/python'))

import pytest

from Solution1314_MatrixBlockSum import Solution1314_MatrixBlockSum


def test_example1():
    assert Solution1314_MatrixBlockSum().matrixBlockSum([[1, 2, 3], [4, 5, 6], [7, 8, 9]], 1) == [[12, 21, 16], [27, 45, 33], [24, 39, 28]]


def test_example2():
    assert Solution1314_MatrixBlockSum().matrixBlockSum([[1, 2, 3], [4, 5, 6], [7, 8, 9]], 2) == [[45, 45, 45], [45, 45, 45], [45, 45, 45]]
