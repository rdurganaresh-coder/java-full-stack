import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0963_minimum_area_rectangle_ii/python'))

import pytest

from Solution0963_MinimumAreaRectangleIi import Solution0963_MinimumAreaRectangleIi


def test_example1():
    assert Solution0963_MinimumAreaRectangleIi().minAreaFreeRect([[1, 2], [2, 1], [1, 0], [0, 1]]) == pytest.approx(2.0, abs=1e-5)


def test_example2():
    assert Solution0963_MinimumAreaRectangleIi().minAreaFreeRect([[0, 1], [2, 1], [1, 1], [1, 0], [2, 0]]) == pytest.approx(1.0, abs=1e-5)


def test_example3():
    assert Solution0963_MinimumAreaRectangleIi().minAreaFreeRect([[0, 3], [1, 2], [3, 1], [1, 3], [2, 1]]) == 0
