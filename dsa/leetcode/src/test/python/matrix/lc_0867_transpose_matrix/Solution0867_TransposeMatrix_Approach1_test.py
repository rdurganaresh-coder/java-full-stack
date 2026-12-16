import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0867_transpose_matrix/python'))

import pytest

from Solution0867_TransposeMatrix_Approach1 import Solution0867_TransposeMatrix_Approach1


def test_example1():
    assert Solution0867_TransposeMatrix_Approach1().transpose([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == [[1, 4, 7], [2, 5, 8], [3, 6, 9]]


def test_example2():
    assert Solution0867_TransposeMatrix_Approach1().transpose([[1, 2, 3], [4, 5, 6]]) == [[1, 4], [2, 5], [3, 6]]
