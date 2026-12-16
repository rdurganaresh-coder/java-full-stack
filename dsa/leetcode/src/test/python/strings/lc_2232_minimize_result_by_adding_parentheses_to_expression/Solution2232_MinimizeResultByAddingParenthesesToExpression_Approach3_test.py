import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2232_minimize_result_by_adding_parentheses_to_expression/python'))

import pytest

from Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3 import Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3


def test_example1():
    assert Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3().minimizeResult('247+38') == '2(47+38)'


def test_example2():
    assert Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3().minimizeResult('12+34') == '1(2+3)4'


def test_example3():
    assert Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3().minimizeResult('999+999') == '(999+999)'
