import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0766_toeplitz_matrix/python'))

import pytest

from Solution0766_ToeplitzMatrix import Solution0766_ToeplitzMatrix


def test_example1():
    assert Solution0766_ToeplitzMatrix().isToeplitzMatrix([[1, 2, 3, 4], [5, 1, 2, 3], [9, 5, 1, 2]]) == True


def test_example2():
    assert Solution0766_ToeplitzMatrix().isToeplitzMatrix([[1, 2], [2, 2]]) == False
