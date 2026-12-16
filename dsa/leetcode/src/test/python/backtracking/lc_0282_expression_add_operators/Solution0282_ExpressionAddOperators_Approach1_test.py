import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0282_expression_add_operators/python'))

import pytest

from Solution0282_ExpressionAddOperators_Approach1 import Solution0282_ExpressionAddOperators_Approach1


def test_example1():
    assert Solution0282_ExpressionAddOperators_Approach1().addOperators('123', 6) == ['1*2*3', '1+2+3']


def test_example2():
    assert Solution0282_ExpressionAddOperators_Approach1().addOperators('232', 8) == ['2*3+2', '2+3*2']


def test_example3():
    assert Solution0282_ExpressionAddOperators_Approach1().addOperators('3456237490', 9191) == []
