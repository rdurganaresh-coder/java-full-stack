import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0119_pascal_s_triangle_ii/python'))

import pytest

from Solution0119_PascalSTriangleIi import Solution0119_PascalSTriangleIi


def test_example1():
    assert Solution0119_PascalSTriangleIi().getRow(3) == [1, 3, 3, 1]


def test_example2():
    assert Solution0119_PascalSTriangleIi().getRow(0) == [1]


def test_example3():
    assert Solution0119_PascalSTriangleIi().getRow(1) == [1, 1]
