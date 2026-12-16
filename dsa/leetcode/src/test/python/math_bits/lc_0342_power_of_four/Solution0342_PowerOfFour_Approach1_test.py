import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0342_power_of_four/python'))

import pytest

from Solution0342_PowerOfFour_Approach1 import Solution0342_PowerOfFour_Approach1


def test_example1():
    assert Solution0342_PowerOfFour_Approach1().isPowerOfFour(16) == True


def test_example2():
    assert Solution0342_PowerOfFour_Approach1().isPowerOfFour(5) == False


def test_example3():
    assert Solution0342_PowerOfFour_Approach1().isPowerOfFour(1) == True
