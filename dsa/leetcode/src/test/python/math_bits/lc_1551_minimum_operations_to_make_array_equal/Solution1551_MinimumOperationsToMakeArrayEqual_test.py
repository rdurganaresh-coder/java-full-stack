import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1551_minimum_operations_to_make_array_equal/python'))

import pytest

from Solution1551_MinimumOperationsToMakeArrayEqual import Solution1551_MinimumOperationsToMakeArrayEqual


def test_example1():
    assert Solution1551_MinimumOperationsToMakeArrayEqual().minOperations(3) == 2


def test_example2():
    assert Solution1551_MinimumOperationsToMakeArrayEqual().minOperations(6) == 9
