import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_3542_minimum_operations_to_convert_all_elements_to_zero/python'))

import pytest

from Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3 import Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3


def test_example1():
    assert Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3().minOperations([0, 2]) == 1


def test_example2():
    assert Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3().minOperations([3, 1, 2, 1]) == 3


def test_example3():
    assert Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3().minOperations([1, 2, 1, 2, 1, 2]) == 4
