import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1190_reverse_substrings_between_each_pair_of_parentheses/python'))

import pytest

from Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2 import Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2


def test_example1():
    assert Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2().reverseParentheses('(abcd)') == 'dcba'


def test_example2():
    assert Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2().reverseParentheses('(u(love)i)') == 'iloveu'


def test_example3():
    assert Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2().reverseParentheses('(ed(et(oc))el)') == 'leetcode'
