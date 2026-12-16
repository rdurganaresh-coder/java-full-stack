import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2749_minimum_operations_to_make_the_integer_zero/python'))

import pytest

from Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3 import Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3


def test_example1():
    assert Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3().makeTheIntegerZero(3, -2) == 3


def test_example2():
    assert Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3().makeTheIntegerZero(5, 7) == -1
