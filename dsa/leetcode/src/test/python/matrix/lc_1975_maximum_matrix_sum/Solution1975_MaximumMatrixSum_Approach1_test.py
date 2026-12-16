import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1975_maximum_matrix_sum/python'))

import pytest

from Solution1975_MaximumMatrixSum_Approach1 import Solution1975_MaximumMatrixSum_Approach1


def test_example1():
    assert Solution1975_MaximumMatrixSum_Approach1().maxMatrixSum([[1, -1], [-1, 1]]) == 4


def test_example2():
    assert Solution1975_MaximumMatrixSum_Approach1().maxMatrixSum([[1, 2, 3], [-1, -2, -3], [1, 2, 3]]) == 16
