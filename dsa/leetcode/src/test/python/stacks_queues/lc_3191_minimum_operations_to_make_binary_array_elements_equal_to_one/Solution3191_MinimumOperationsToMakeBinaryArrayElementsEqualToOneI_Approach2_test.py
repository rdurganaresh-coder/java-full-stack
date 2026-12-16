import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_3191_minimum_operations_to_make_binary_array_elements_equal_to_one/python'))

import pytest

from Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2 import Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2


def test_example1():
    assert Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2().minOperations([0, 1, 1, 1, 0, 0]) == 3


def test_example2():
    assert Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2().minOperations([0, 1, 1, 1]) == -1
