import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0166_fraction_to_recurring_decimal/python'))

import pytest

from Solution0166_FractionToRecurringDecimal_Approach2 import Solution0166_FractionToRecurringDecimal_Approach2


def test_example1():
    assert Solution0166_FractionToRecurringDecimal_Approach2().fractionToDecimal(1, 2) == '0.5'


def test_example2():
    assert Solution0166_FractionToRecurringDecimal_Approach2().fractionToDecimal(2, 1) == '2'


def test_example3():
    assert Solution0166_FractionToRecurringDecimal_Approach2().fractionToDecimal(4, 333) == '0.(012)'
