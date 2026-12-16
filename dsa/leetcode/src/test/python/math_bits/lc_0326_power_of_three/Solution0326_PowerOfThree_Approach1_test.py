import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0326_power_of_three/python'))

import pytest

from Solution0326_PowerOfThree_Approach1 import Solution0326_PowerOfThree_Approach1


def test_example1():
    assert Solution0326_PowerOfThree_Approach1().isPowerOfThree(27) == True


def test_example2():
    assert Solution0326_PowerOfThree_Approach1().isPowerOfThree(0) == False


def test_example3():
    assert Solution0326_PowerOfThree_Approach1().isPowerOfThree(-1) == False
