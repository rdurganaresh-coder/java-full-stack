import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3264_final_array_state_after_k_multiplication_operations_i/python'))

import pytest

from Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2 import Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2


def test_example1():
    assert Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2().getFinalState([2, 1, 3, 5, 6], 5, 2) == [8, 4, 6, 5, 6]


def test_example2():
    assert Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2().getFinalState([1, 2], 3, 4) == [16, 8]
