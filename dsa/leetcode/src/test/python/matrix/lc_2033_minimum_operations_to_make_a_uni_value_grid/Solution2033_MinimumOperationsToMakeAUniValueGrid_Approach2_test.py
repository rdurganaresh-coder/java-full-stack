import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2033_minimum_operations_to_make_a_uni_value_grid/python'))

import pytest

from Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2 import Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2


def test_example1():
    assert Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2().minOperations([[2, 4], [6, 8]], 2) == 4


def test_example2():
    assert Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2().minOperations([[1, 5], [2, 3]], 1) == 5


def test_example3():
    assert Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach2().minOperations([[1, 2], [3, 4]], 2) == -1
