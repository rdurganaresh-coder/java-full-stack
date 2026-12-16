import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3066_minimum_operations_to_exceed_threshold_value_ii/python'))

import pytest

from Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3 import Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3


def test_example1():
    assert Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3().minOperations([2, 11, 10, 1, 3], 10) == 2


def test_example2():
    assert Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3().minOperations([1, 1, 2, 4, 9], 20) == 4
