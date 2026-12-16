import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1686_stone_game_vi/python'))

import pytest

from Solution1686_StoneGameVi import Solution1686_StoneGameVi


def test_example1():
    assert Solution1686_StoneGameVi().stoneGameVI([1, 3], [2, 1]) == 1


def test_example2():
    assert Solution1686_StoneGameVi().stoneGameVI([1, 2], [3, 1]) == 0


def test_example3():
    assert Solution1686_StoneGameVi().stoneGameVI([2, 4, 3], [1, 6, 7]) == -1
