import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2116_check_if_a_parentheses_string_can_be_valid/python'))

import pytest

from Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3 import Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3


def test_example1():
    assert Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3().canBeValid('))()))', '010100') == True


def test_example2():
    assert Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3().canBeValid('()()', '0000') == True


def test_example3():
    assert Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3().canBeValid(')', '0') == False


def test_example4():
    assert Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3().canBeValid('(((())(((())', '111111010111') == True
