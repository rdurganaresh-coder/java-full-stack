import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0150_evaluate_reverse_polish_notation/python'))

import pytest

from Solution0150_EvaluateReversePolishNotation import Solution0150_EvaluateReversePolishNotation


def test_example1():
    assert Solution0150_EvaluateReversePolishNotation().evalRPN(['2', '1', '+', '3', '*']) == 9


def test_example2():
    assert Solution0150_EvaluateReversePolishNotation().evalRPN(['4', '13', '5', '/', '+']) == 6


def test_example3():
    assert Solution0150_EvaluateReversePolishNotation().evalRPN(['10', '6', '9', '3', '+', '-11', '*', '/', '*', '17', '+', '5', '+']) == 22
