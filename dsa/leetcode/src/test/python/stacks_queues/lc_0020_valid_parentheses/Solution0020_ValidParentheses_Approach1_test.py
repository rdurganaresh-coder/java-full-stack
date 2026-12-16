import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0020_valid_parentheses/python'))

import pytest

from Solution0020_ValidParentheses_Approach1 import Solution0020_ValidParentheses_Approach1


def test_example1():
    assert Solution0020_ValidParentheses_Approach1().isValid('()') == True


def test_example2():
    assert Solution0020_ValidParentheses_Approach1().isValid('()[]{}') == True


def test_example3():
    assert Solution0020_ValidParentheses_Approach1().isValid('(]') == False


def test_example4():
    assert Solution0020_ValidParentheses_Approach1().isValid('([])') == True


def test_example5():
    assert Solution0020_ValidParentheses_Approach1().isValid('([)]') == False
