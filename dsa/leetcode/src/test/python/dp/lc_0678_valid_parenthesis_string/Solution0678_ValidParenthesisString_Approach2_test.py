import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0678_valid_parenthesis_string/python'))

import pytest

from Solution0678_ValidParenthesisString_Approach2 import Solution0678_ValidParenthesisString_Approach2


def test_example1():
    assert Solution0678_ValidParenthesisString_Approach2().checkValidString('()') == True


def test_example2():
    assert Solution0678_ValidParenthesisString_Approach2().checkValidString('(*)') == True


def test_example3():
    assert Solution0678_ValidParenthesisString_Approach2().checkValidString('(*))') == True


def test_example4():
    assert Solution0678_ValidParenthesisString_Approach2().checkValidString('(') == False
