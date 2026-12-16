import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0736_parse_lisp_expression/python'))

import pytest

from Solution0736_ParseLispExpression import Solution0736_ParseLispExpression


def test_example1():
    assert Solution0736_ParseLispExpression().evaluate('(let x 2 (mult x (let x 3 y 4 (add x y))))') == 14


def test_example2():
    assert Solution0736_ParseLispExpression().evaluate('(let x 3 x 2 x)') == 2


def test_example3():
    assert Solution0736_ParseLispExpression().evaluate('(let x 1 y 2 x (add x y) (add x y))') == 5
