import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2869_minimum_operations_to_collect_elements/python'))

import pytest

from Solution2869_MinimumOperationsToCollectElements import Solution2869_MinimumOperationsToCollectElements


def test_example1():
    assert Solution2869_MinimumOperationsToCollectElements().minOperations([3, 1, 5, 4, 2], 2) == 4


def test_example2():
    assert Solution2869_MinimumOperationsToCollectElements().minOperations([3, 1, 5, 4, 2], 5) == 5


def test_example3():
    assert Solution2869_MinimumOperationsToCollectElements().minOperations([3, 2, 5, 3, 1], 3) == 4
