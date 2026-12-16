import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2897_apply_operations_on_array_to_maximize_sum_of_squares/python'))

import pytest

from Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2 import Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2


def test_example1():
    assert Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2().maxSum([2, 6, 5, 8], 2) == 261


def test_example2():
    assert Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2().maxSum([4, 5, 4, 7], 3) == 90
