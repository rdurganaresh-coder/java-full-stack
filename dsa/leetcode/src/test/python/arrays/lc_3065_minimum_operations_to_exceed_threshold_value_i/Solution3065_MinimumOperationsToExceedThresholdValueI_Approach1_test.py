import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3065_minimum_operations_to_exceed_threshold_value_i/python'))

import pytest

from Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1 import Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1


def test_example1():
    assert Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1().minOperations([2, 11, 10, 1, 3], 10) == 3


def test_example2():
    assert Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1().minOperations([1, 1, 2, 4, 9], 1) == 0


def test_example3():
    assert Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1().minOperations([1, 1, 2, 4, 9], 9) == 4
