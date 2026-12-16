import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1931_painting_a_grid_with_three_different_colors/python'))

import pytest

from Solution1931_PaintingAGridWithThreeDifferentColors_Approach1 import Solution1931_PaintingAGridWithThreeDifferentColors_Approach1


def test_example1():
    assert Solution1931_PaintingAGridWithThreeDifferentColors_Approach1().colorTheGrid(1, 1) == 3


def test_example2():
    assert Solution1931_PaintingAGridWithThreeDifferentColors_Approach1().colorTheGrid(1, 2) == 6


def test_example3():
    assert Solution1931_PaintingAGridWithThreeDifferentColors_Approach1().colorTheGrid(5, 5) == 580986
