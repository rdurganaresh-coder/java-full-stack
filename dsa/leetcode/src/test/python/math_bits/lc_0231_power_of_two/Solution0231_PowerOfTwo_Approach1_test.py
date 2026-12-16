import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0231_power_of_two/python'))

import pytest

from Solution0231_PowerOfTwo_Approach1 import Solution0231_PowerOfTwo_Approach1


def test_example1():
    assert Solution0231_PowerOfTwo_Approach1().isPowerOfTwo(1) == True


def test_example2():
    assert Solution0231_PowerOfTwo_Approach1().isPowerOfTwo(16) == True


def test_example3():
    assert Solution0231_PowerOfTwo_Approach1().isPowerOfTwo(3) == False
