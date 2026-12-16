import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0970_powerful_integers/python'))

import pytest

from Solution0970_PowerfulIntegers_Approach1 import Solution0970_PowerfulIntegers_Approach1


def test_example1():
    assert sorted(map(repr, Solution0970_PowerfulIntegers_Approach1().powerfulIntegers(2, 3, 10))) == sorted(map(repr, [2, 3, 4, 5, 7, 9, 10]))


def test_example2():
    assert sorted(map(repr, Solution0970_PowerfulIntegers_Approach1().powerfulIntegers(3, 5, 15))) == sorted(map(repr, [2, 4, 6, 8, 10, 14]))
