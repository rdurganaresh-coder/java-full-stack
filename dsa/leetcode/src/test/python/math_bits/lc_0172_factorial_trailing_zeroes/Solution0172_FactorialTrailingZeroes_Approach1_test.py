import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0172_factorial_trailing_zeroes/python'))

import pytest

from Solution0172_FactorialTrailingZeroes_Approach1 import Solution0172_FactorialTrailingZeroes_Approach1


def test_example1():
    assert Solution0172_FactorialTrailingZeroes_Approach1().trailingZeroes(3) == 0


def test_example2():
    assert Solution0172_FactorialTrailingZeroes_Approach1().trailingZeroes(5) == 1


def test_example3():
    assert Solution0172_FactorialTrailingZeroes_Approach1().trailingZeroes(0) == 0
