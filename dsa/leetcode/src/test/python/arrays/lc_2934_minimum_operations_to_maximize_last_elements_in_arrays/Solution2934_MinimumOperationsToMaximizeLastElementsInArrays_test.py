import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2934_minimum_operations_to_maximize_last_elements_in_arrays/python'))

import pytest

from Solution2934_MinimumOperationsToMaximizeLastElementsInArrays import Solution2934_MinimumOperationsToMaximizeLastElementsInArrays


def test_example1():
    assert Solution2934_MinimumOperationsToMaximizeLastElementsInArrays().minOperations([1, 2, 7], [4, 5, 3]) == 1


def test_example2():
    assert Solution2934_MinimumOperationsToMaximizeLastElementsInArrays().minOperations([2, 3, 4, 5, 9], [8, 8, 4, 4, 4]) == 2


def test_example3():
    assert Solution2934_MinimumOperationsToMaximizeLastElementsInArrays().minOperations([1, 5, 4], [2, 5, 3]) == -1
