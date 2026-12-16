import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1190_reverse_substrings_between_each_pair_of_parentheses/python'))

import pytest

from Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1 import Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1


def test_example1():
    assert Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1().reverseParentheses('(abcd)') == 'dcba'


def test_example2():
    assert Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1().reverseParentheses('(u(love)i)') == 'iloveu'


def test_example3():
    assert Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1().reverseParentheses('(ed(et(oc))el)') == 'leetcode'
