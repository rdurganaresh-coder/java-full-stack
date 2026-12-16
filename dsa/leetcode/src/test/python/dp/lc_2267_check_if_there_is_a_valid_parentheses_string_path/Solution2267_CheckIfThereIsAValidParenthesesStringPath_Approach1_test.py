import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2267_check_if_there_is_a_valid_parentheses_string_path/python'))

import pytest

from Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1 import Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1


def test_example1():
    assert Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1().hasValidPath([['(', '(', '('], [')', '(', ')'], ['(', '(', ')'], ['(', '(', ')']]) == True


def test_example2():
    assert Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1().hasValidPath([[')', ')'], ['(', '(']]) == False
