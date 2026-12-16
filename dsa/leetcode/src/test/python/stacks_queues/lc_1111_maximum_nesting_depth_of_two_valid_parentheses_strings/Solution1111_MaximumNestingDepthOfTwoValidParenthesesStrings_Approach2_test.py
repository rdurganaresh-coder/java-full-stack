import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1111_maximum_nesting_depth_of_two_valid_parentheses_strings/python'))

import pytest

from Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2 import Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2


def test_example1():
    assert Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2().maxDepthAfterSplit('(()())') == [0, 1, 1, 1, 1, 0]


def test_example2():
    assert Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2().maxDepthAfterSplit('()(())()') == [0, 0, 0, 1, 1, 0, 1, 1]
