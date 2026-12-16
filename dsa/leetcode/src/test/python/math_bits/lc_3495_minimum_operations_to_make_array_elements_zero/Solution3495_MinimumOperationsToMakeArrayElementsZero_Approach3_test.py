import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3495_minimum_operations_to_make_array_elements_zero/python'))

import pytest

from Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3 import Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3


def test_example1():
    assert Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3().minOperations([[1, 2], [2, 4]]) == 3


def test_example2():
    assert Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3().minOperations([[2, 6]]) == 4
