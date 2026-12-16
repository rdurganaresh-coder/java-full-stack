import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0022_generate_parentheses/python'))

import pytest

from Solution0022_GenerateParentheses_Approach1 import Solution0022_GenerateParentheses_Approach1


def test_example1():
    assert Solution0022_GenerateParentheses_Approach1().generateParenthesis(3) == ['((()))', '(()())', '(())()', '()(())', '()()()']


def test_example2():
    assert Solution0022_GenerateParentheses_Approach1().generateParenthesis(1) == ['()']
