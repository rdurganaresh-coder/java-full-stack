import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2571_minimum_operations_to_reduce_an_integer_to_0/python'))

import pytest

from Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1 import Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1


def test_example1():
    assert Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1().minOperations(39) == 3


def test_example2():
    assert Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1().minOperations(54) == 3
