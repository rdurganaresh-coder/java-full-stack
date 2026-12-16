import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1005_maximize_sum_of_array_after_k_negations/python'))

import pytest

from Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2 import Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2


def test_example1():
    assert Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2().largestSumAfterKNegations([4, 2, 3], 1) == 5


def test_example2():
    assert Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2().largestSumAfterKNegations([3, -1, 0, 2], 3) == 6


def test_example3():
    assert Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2().largestSumAfterKNegations([2, -3, -1, 5, -4], 2) == 13
