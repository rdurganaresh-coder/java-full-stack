import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0223_rectangle_area/python'))

import pytest

from Solution0223_RectangleArea import Solution0223_RectangleArea


def test_example1():
    assert Solution0223_RectangleArea().computeArea(-3, 0, 3, 4, 0, -1, 9, 2) == 45


def test_example2():
    assert Solution0223_RectangleArea().computeArea(-2, -2, 2, 2, -2, -2, 2, 2) == 16
