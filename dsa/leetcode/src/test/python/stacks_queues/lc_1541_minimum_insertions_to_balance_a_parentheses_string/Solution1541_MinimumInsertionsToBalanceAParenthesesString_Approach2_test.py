import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1541_minimum_insertions_to_balance_a_parentheses_string/python'))

import pytest

from Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2 import Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2


def test_example1():
    assert Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2().minInsertions('(()))') == 1


def test_example2():
    assert Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2().minInsertions('())') == 0


def test_example3():
    assert Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2().minInsertions('))())(') == 3
