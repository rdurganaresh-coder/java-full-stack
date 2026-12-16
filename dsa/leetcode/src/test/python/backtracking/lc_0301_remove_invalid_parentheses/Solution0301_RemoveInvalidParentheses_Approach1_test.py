import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0301_remove_invalid_parentheses/python'))

import pytest

from Solution0301_RemoveInvalidParentheses_Approach1 import Solution0301_RemoveInvalidParentheses_Approach1


def test_example1():
    assert sorted(map(repr, Solution0301_RemoveInvalidParentheses_Approach1().removeInvalidParentheses('()())()'))) == sorted(map(repr, ['(())()', '()()()']))


def test_example2():
    assert sorted(map(repr, Solution0301_RemoveInvalidParentheses_Approach1().removeInvalidParentheses('(a)())()'))) == sorted(map(repr, ['(a())()', '(a)()()']))


def test_example3():
    assert sorted(map(repr, Solution0301_RemoveInvalidParentheses_Approach1().removeInvalidParentheses(')('))) == sorted(map(repr, ['']))
