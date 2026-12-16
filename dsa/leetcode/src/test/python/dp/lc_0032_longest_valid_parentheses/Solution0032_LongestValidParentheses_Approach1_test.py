import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0032_longest_valid_parentheses/python'))

import pytest

from Solution0032_LongestValidParentheses_Approach1 import Solution0032_LongestValidParentheses_Approach1


def test_example1():
    assert Solution0032_LongestValidParentheses_Approach1().longestValidParentheses('(()') == 2


def test_example2():
    assert Solution0032_LongestValidParentheses_Approach1().longestValidParentheses(')()())') == 4


def test_example3():
    assert Solution0032_LongestValidParentheses_Approach1().longestValidParentheses('') == 0
