import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0054_spiral_matrix/python'))

import pytest

from Solution0054_SpiralMatrix_Approach3 import Solution0054_SpiralMatrix_Approach3


def test_example1():
    assert Solution0054_SpiralMatrix_Approach3().spiralOrder([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == [1, 2, 3, 6, 9, 8, 7, 4, 5]


def test_example2():
    assert Solution0054_SpiralMatrix_Approach3().spiralOrder([[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]]) == [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
