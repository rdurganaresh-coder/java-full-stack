import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0812_largest_triangle_area/python'))

import pytest

from Solution0812_LargestTriangleArea_Approach3 import Solution0812_LargestTriangleArea_Approach3


def test_example1():
    assert Solution0812_LargestTriangleArea_Approach3().largestTriangleArea([[0, 0], [0, 1], [1, 0], [0, 2], [2, 0]]) == pytest.approx(2.0, abs=1e-5)


def test_example2():
    assert Solution0812_LargestTriangleArea_Approach3().largestTriangleArea([[1, 0], [0, 0], [0, 1]]) == pytest.approx(0.5, abs=1e-5)
