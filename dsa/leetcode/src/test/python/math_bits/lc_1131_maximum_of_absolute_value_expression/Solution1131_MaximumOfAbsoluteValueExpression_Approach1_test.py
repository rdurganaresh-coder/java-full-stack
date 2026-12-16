import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1131_maximum_of_absolute_value_expression/python'))

import pytest

from Solution1131_MaximumOfAbsoluteValueExpression_Approach1 import Solution1131_MaximumOfAbsoluteValueExpression_Approach1


def test_example1():
    assert Solution1131_MaximumOfAbsoluteValueExpression_Approach1().maxAbsValExpr([1, 2, 3, 4], [-1, 4, 5, 6]) == 13


def test_example2():
    assert Solution1131_MaximumOfAbsoluteValueExpression_Approach1().maxAbsValExpr([1, -2, -5, 0, 10], [0, -2, -1, -7, -4]) == 20
