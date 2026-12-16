import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0227_basic_calculator_ii/python'))

import pytest

from Solution0227_BasicCalculatorIi import Solution0227_BasicCalculatorIi


def test_example1():
    assert Solution0227_BasicCalculatorIi().calculate('3+2*2') == 7


def test_example2():
    assert Solution0227_BasicCalculatorIi().calculate(' 3/2 ') == 1


def test_example3():
    assert Solution0227_BasicCalculatorIi().calculate(' 3+5 / 2 ') == 5
