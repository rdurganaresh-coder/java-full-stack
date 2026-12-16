import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1219_path_with_maximum_gold/python'))

import pytest

from Solution1219_PathWithMaximumGold_Approach2 import Solution1219_PathWithMaximumGold_Approach2


def test_example1():
    assert Solution1219_PathWithMaximumGold_Approach2().getMaximumGold([[0, 6, 0], [5, 8, 7], [0, 9, 0]]) == 24


def test_example2():
    assert Solution1219_PathWithMaximumGold_Approach2().getMaximumGold([[1, 0, 7], [2, 0, 6], [3, 4, 5], [0, 3, 0], [9, 0, 20]]) == 28
