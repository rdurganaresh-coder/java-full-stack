import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0241_different_ways_to_add_parentheses/python'))

import pytest

from Solution0241_DifferentWaysToAddParentheses_Approach2 import Solution0241_DifferentWaysToAddParentheses_Approach2


def test_example1():
    assert sorted(map(repr, Solution0241_DifferentWaysToAddParentheses_Approach2().diffWaysToCompute('2-1-1'))) == sorted(map(repr, [0, 2]))


def test_example2():
    assert sorted(map(repr, Solution0241_DifferentWaysToAddParentheses_Approach2().diffWaysToCompute('2*3-4*5'))) == sorted(map(repr, [-34, -14, -10, -10, 10]))
