import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1807_evaluate_the_bracket_pairs_of_a_string/python'))

import pytest

from Solution1807_EvaluateTheBracketPairsOfAString_Approach3 import Solution1807_EvaluateTheBracketPairsOfAString_Approach3


def test_example1():
    assert Solution1807_EvaluateTheBracketPairsOfAString_Approach3().evaluate('(name)is(age)yearsold', [['name', 'bob'], ['age', 'two']]) == 'bobistwoyearsold'


def test_example2():
    assert Solution1807_EvaluateTheBracketPairsOfAString_Approach3().evaluate('hi(name)', [['a', 'b']]) == 'hi?'


def test_example3():
    assert Solution1807_EvaluateTheBracketPairsOfAString_Approach3().evaluate('(a)(a)(a)aaa', [['a', 'yes']]) == 'yesyesyesaaa'
