import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0856_score_of_parentheses/python'))

import pytest

from Solution0856_ScoreOfParentheses_Approach2 import Solution0856_ScoreOfParentheses_Approach2


def test_example1():
    assert Solution0856_ScoreOfParentheses_Approach2().scoreOfParentheses('()') == 1


def test_example2():
    assert Solution0856_ScoreOfParentheses_Approach2().scoreOfParentheses('(())') == 2


def test_example3():
    assert Solution0856_ScoreOfParentheses_Approach2().scoreOfParentheses('()()') == 2
