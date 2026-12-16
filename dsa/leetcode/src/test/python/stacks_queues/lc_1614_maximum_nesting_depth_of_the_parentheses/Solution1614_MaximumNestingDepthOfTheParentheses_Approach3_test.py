import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1614_maximum_nesting_depth_of_the_parentheses/python'))

import pytest

from Solution1614_MaximumNestingDepthOfTheParentheses_Approach3 import Solution1614_MaximumNestingDepthOfTheParentheses_Approach3


def test_example1():
    assert Solution1614_MaximumNestingDepthOfTheParentheses_Approach3().maxDepth('(1+(2*3)+((8)/4))+1') == 3


def test_example2():
    assert Solution1614_MaximumNestingDepthOfTheParentheses_Approach3().maxDepth('(1)+((2))+(((3)))') == 3


def test_example3():
    assert Solution1614_MaximumNestingDepthOfTheParentheses_Approach3().maxDepth('()(())((()()))') == 3
