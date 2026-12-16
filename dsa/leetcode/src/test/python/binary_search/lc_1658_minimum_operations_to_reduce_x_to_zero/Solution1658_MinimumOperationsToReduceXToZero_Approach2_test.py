import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1658_minimum_operations_to_reduce_x_to_zero/python'))

import pytest

from Solution1658_MinimumOperationsToReduceXToZero_Approach2 import Solution1658_MinimumOperationsToReduceXToZero_Approach2


def test_example1():
    assert Solution1658_MinimumOperationsToReduceXToZero_Approach2().minOperations([1, 1, 4, 2, 3], 5) == 2


def test_example2():
    assert Solution1658_MinimumOperationsToReduceXToZero_Approach2().minOperations([5, 6, 7, 8, 9], 4) == -1


def test_example3():
    assert Solution1658_MinimumOperationsToReduceXToZero_Approach2().minOperations([3, 2, 20, 1, 1, 3], 10) == 5
