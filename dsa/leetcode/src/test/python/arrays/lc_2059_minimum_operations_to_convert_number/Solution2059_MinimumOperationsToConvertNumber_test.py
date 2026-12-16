import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2059_minimum_operations_to_convert_number/python'))

import pytest

from Solution2059_MinimumOperationsToConvertNumber import Solution2059_MinimumOperationsToConvertNumber


def test_example1():
    assert Solution2059_MinimumOperationsToConvertNumber().minimumOperations([2, 4, 12], 2, 12) == 2


def test_example2():
    assert Solution2059_MinimumOperationsToConvertNumber().minimumOperations([3, 5, 7], 0, -4) == 2


def test_example3():
    assert Solution2059_MinimumOperationsToConvertNumber().minimumOperations([2, 8, 16], 0, 1) == -1
