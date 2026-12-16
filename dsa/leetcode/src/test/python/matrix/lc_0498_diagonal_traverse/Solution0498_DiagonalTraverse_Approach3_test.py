import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0498_diagonal_traverse/python'))

import pytest

from Solution0498_DiagonalTraverse_Approach3 import Solution0498_DiagonalTraverse_Approach3


def test_example1():
    assert Solution0498_DiagonalTraverse_Approach3().findDiagonalOrder([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == [1, 2, 4, 7, 5, 3, 6, 8, 9]


def test_example2():
    assert Solution0498_DiagonalTraverse_Approach3().findDiagonalOrder([[1, 2], [3, 4]]) == [1, 2, 3, 4]
