import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2980_check_if_bitwise_or_has_trailing_zeros/python'))

import pytest

from Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3 import Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3


def test_example1():
    assert Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3().hasTrailingZeros([1, 2, 3, 4, 5]) == True


def test_example2():
    assert Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3().hasTrailingZeros([2, 4, 8, 16]) == True


def test_example3():
    assert Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3().hasTrailingZeros([1, 3, 5, 7, 9]) == False
