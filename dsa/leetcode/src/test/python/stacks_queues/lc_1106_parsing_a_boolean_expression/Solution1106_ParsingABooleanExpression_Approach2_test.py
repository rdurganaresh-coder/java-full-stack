import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1106_parsing_a_boolean_expression/python'))

import pytest

from Solution1106_ParsingABooleanExpression_Approach2 import Solution1106_ParsingABooleanExpression_Approach2


def test_example1():
    assert Solution1106_ParsingABooleanExpression_Approach2().parseBoolExpr('&(|(f))') == False


def test_example2():
    assert Solution1106_ParsingABooleanExpression_Approach2().parseBoolExpr('|(f,f,f,t)') == True


def test_example3():
    assert Solution1106_ParsingABooleanExpression_Approach2().parseBoolExpr('!(&(f,t))') == True
