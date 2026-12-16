import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1424_diagonal_traverse_ii/python'))

import pytest

from Solution1424_DiagonalTraverseIi_Approach3 import Solution1424_DiagonalTraverseIi_Approach3


def test_example1():
    assert Solution1424_DiagonalTraverseIi_Approach3().findDiagonalOrder([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == [1, 4, 2, 7, 5, 3, 8, 6, 9]


def test_example2():
    assert Solution1424_DiagonalTraverseIi_Approach3().findDiagonalOrder([[1, 2, 3, 4, 5], [6, 7], [8], [9, 10, 11], [12, 13, 14, 15, 16]]) == [1, 6, 2, 8, 7, 3, 9, 4, 12, 10, 5, 13, 11, 14, 15, 16]
