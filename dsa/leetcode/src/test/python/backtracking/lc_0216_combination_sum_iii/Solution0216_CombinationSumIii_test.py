import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0216_combination_sum_iii/python'))

import pytest

from Solution0216_CombinationSumIii import Solution0216_CombinationSumIii


def test_example1():
    assert sorted(map(repr, Solution0216_CombinationSumIii().combinationSum3(3, 7))) == sorted(map(repr, [[1, 2, 4]]))


def test_example2():
    assert sorted(map(repr, Solution0216_CombinationSumIii().combinationSum3(3, 9))) == sorted(map(repr, [[1, 2, 6], [1, 3, 5], [2, 3, 4]]))


def test_example3():
    assert sorted(map(repr, Solution0216_CombinationSumIii().combinationSum3(4, 1))) == sorted(map(repr, []))
