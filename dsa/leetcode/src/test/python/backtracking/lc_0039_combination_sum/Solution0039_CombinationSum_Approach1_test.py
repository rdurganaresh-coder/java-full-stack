import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0039_combination_sum/python'))

import pytest

from Solution0039_CombinationSum_Approach1 import Solution0039_CombinationSum_Approach1


def test_example1():
    assert sorted(map(repr, Solution0039_CombinationSum_Approach1().combinationSum([2, 3, 6, 7], 7))) == sorted(map(repr, [[2, 2, 3], [7]]))


def test_example2():
    assert sorted(map(repr, Solution0039_CombinationSum_Approach1().combinationSum([2, 3, 5], 8))) == sorted(map(repr, [[2, 2, 2, 2], [2, 3, 3], [3, 5]]))


def test_example3():
    assert sorted(map(repr, Solution0039_CombinationSum_Approach1().combinationSum([2], 1))) == sorted(map(repr, []))
