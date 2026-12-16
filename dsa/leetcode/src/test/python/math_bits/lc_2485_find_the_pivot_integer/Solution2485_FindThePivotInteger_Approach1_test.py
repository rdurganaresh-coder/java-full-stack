import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2485_find_the_pivot_integer/python'))

import pytest

from Solution2485_FindThePivotInteger_Approach1 import Solution2485_FindThePivotInteger_Approach1


def test_example1():
    assert Solution2485_FindThePivotInteger_Approach1().pivotInteger(8) == 6


def test_example2():
    assert Solution2485_FindThePivotInteger_Approach1().pivotInteger(1) == 1


def test_example3():
    assert Solution2485_FindThePivotInteger_Approach1().pivotInteger(4) == -1
