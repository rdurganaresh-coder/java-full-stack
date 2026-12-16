import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0399_evaluate_division/python'))

import pytest

from Solution0399_EvaluateDivision import Solution0399_EvaluateDivision


def test_example1():
    assert Solution0399_EvaluateDivision().calcEquation([['a', 'b'], ['b', 'c']], [2.0, 3.0], [['a', 'c'], ['b', 'a'], ['a', 'e'], ['a', 'a'], ['x', 'x']]) == [6.0, 0.5, -1.0, 1.0, -1.0]


def test_example2():
    assert Solution0399_EvaluateDivision().calcEquation([['a', 'b'], ['b', 'c'], ['bc', 'cd']], [1.5, 2.5, 5.0], [['a', 'c'], ['c', 'b'], ['bc', 'cd'], ['cd', 'bc']]) == [3.75, 0.4, 5.0, 0.2]


def test_example3():
    assert Solution0399_EvaluateDivision().calcEquation([['a', 'b']], [0.5], [['a', 'b'], ['b', 'a'], ['a', 'c'], ['x', 'y']]) == [0.5, 2.0, -1.0, -1.0]
