import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0921_minimum_add_to_make_parentheses_valid/python'))

import pytest

from Solution0921_MinimumAddToMakeParenthesesValid_Approach2 import Solution0921_MinimumAddToMakeParenthesesValid_Approach2


def test_example1():
    assert Solution0921_MinimumAddToMakeParenthesesValid_Approach2().minAddToMakeValid('())') == 1


def test_example2():
    assert Solution0921_MinimumAddToMakeParenthesesValid_Approach2().minAddToMakeValid('(((') == 3
