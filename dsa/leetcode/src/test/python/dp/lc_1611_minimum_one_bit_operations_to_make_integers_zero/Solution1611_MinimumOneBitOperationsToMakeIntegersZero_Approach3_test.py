import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1611_minimum_one_bit_operations_to_make_integers_zero/python'))

import pytest

from Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3 import Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3


def test_example1():
    assert Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3().minimumOneBitOperations(3) == 2


def test_example2():
    assert Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3().minimumOneBitOperations(6) == 4
