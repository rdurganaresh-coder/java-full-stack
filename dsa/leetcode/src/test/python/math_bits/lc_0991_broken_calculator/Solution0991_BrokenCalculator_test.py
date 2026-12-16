import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0991_broken_calculator/python'))

import pytest

from Solution0991_BrokenCalculator import Solution0991_BrokenCalculator


def test_example1():
    assert Solution0991_BrokenCalculator().brokenCalc(2, 3) == 2


def test_example2():
    assert Solution0991_BrokenCalculator().brokenCalc(5, 8) == 2


def test_example3():
    assert Solution0991_BrokenCalculator().brokenCalc(3, 10) == 3
