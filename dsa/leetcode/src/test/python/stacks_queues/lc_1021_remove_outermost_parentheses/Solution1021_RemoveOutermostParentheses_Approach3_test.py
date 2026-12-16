import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1021_remove_outermost_parentheses/python'))

import pytest

from Solution1021_RemoveOutermostParentheses_Approach3 import Solution1021_RemoveOutermostParentheses_Approach3


def test_example1():
    assert Solution1021_RemoveOutermostParentheses_Approach3().removeOuterParentheses('(()())(())') == '()()()'


def test_example2():
    assert Solution1021_RemoveOutermostParentheses_Approach3().removeOuterParentheses('(()())(())(()(()))') == '()()()()(())'


def test_example3():
    assert Solution1021_RemoveOutermostParentheses_Approach3().removeOuterParentheses('()()') == ''
