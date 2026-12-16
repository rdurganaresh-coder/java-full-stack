import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2679_sum_in_a_matrix/python'))

import pytest

from Solution2679_SumInAMatrix_Approach2 import Solution2679_SumInAMatrix_Approach2


def test_example1():
    assert Solution2679_SumInAMatrix_Approach2().matrixSum([[7, 2, 1], [6, 4, 2], [6, 5, 3], [3, 2, 1]]) == 15


def test_example2():
    assert Solution2679_SumInAMatrix_Approach2().matrixSum([[1]]) == 1
