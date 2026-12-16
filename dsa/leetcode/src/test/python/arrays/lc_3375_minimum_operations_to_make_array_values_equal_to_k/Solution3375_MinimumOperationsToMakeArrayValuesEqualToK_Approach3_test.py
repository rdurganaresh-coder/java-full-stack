import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3375_minimum_operations_to_make_array_values_equal_to_k/python'))

import pytest

from Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3 import Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3


def test_example1():
    assert Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3().minOperations([5, 2, 5, 4, 5], 2) == 2


def test_example2():
    assert Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3().minOperations([2, 1, 2], 2) == -1


def test_example3():
    assert Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3().minOperations([9, 7, 5, 3], 1) == 4
