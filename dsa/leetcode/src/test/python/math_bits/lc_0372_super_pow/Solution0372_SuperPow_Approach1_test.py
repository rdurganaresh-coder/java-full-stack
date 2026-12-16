import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0372_super_pow/python'))

import pytest

from Solution0372_SuperPow_Approach1 import Solution0372_SuperPow_Approach1


def test_example1():
    assert Solution0372_SuperPow_Approach1().superPow(2, [3]) == 8


def test_example2():
    assert Solution0372_SuperPow_Approach1().superPow(2, [1, 0]) == 1024


def test_example3():
    assert Solution0372_SuperPow_Approach1().superPow(1, [4, 3, 3, 8, 5, 2]) == 1
