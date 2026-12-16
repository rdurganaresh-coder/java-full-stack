import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3192_minimum_operations_to_make_binary_array_elements_equal_to_one/python'))

import pytest

from Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi import Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi


def test_example1():
    assert Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi().minOperations([0, 1, 1, 0, 1]) == 4


def test_example2():
    assert Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi().minOperations([1, 0, 0, 0]) == 1
