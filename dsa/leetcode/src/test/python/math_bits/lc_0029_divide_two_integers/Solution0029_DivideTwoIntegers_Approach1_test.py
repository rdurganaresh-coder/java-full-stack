import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0029_divide_two_integers/python'))

import pytest

from Solution0029_DivideTwoIntegers_Approach1 import Solution0029_DivideTwoIntegers_Approach1


def test_example1():
    assert Solution0029_DivideTwoIntegers_Approach1().divide(10, 3) == 3


def test_example2():
    assert Solution0029_DivideTwoIntegers_Approach1().divide(7, -3) == -2
