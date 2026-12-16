import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0592_fraction_addition_and_subtraction/python'))

import pytest

from Solution0592_FractionAdditionAndSubtraction_Approach1 import Solution0592_FractionAdditionAndSubtraction_Approach1


def test_example1():
    assert Solution0592_FractionAdditionAndSubtraction_Approach1().fractionAddition('-1/2+1/2') == '0/1'


def test_example2():
    assert Solution0592_FractionAdditionAndSubtraction_Approach1().fractionAddition('-1/2+1/2+1/3') == '1/3'


def test_example3():
    assert Solution0592_FractionAdditionAndSubtraction_Approach1().fractionAddition('1/3-1/2') == '-1/6'
