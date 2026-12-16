import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1074_number_of_submatrices_that_sum_to_target/python'))

import pytest

from Solution1074_NumberOfSubmatricesThatSumToTarget import Solution1074_NumberOfSubmatricesThatSumToTarget


def test_example1():
    assert Solution1074_NumberOfSubmatricesThatSumToTarget().numSubmatrixSumTarget([[0, 1, 0], [1, 1, 1], [0, 1, 0]], 0) == 4


def test_example2():
    assert Solution1074_NumberOfSubmatricesThatSumToTarget().numSubmatrixSumTarget([[1, -1], [-1, 1]], 0) == 5


def test_example3():
    assert Solution1074_NumberOfSubmatricesThatSumToTarget().numSubmatrixSumTarget([[904]], 0) == 0
