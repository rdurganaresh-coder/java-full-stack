import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1034_coloring_a_border/python'))

import pytest

from Solution1034_ColoringABorder_Approach2 import Solution1034_ColoringABorder_Approach2


def test_example1():
    assert Solution1034_ColoringABorder_Approach2().colorBorder([[1, 1], [1, 2]], 0, 0, 3) == [[3, 3], [3, 2]]


def test_example2():
    assert Solution1034_ColoringABorder_Approach2().colorBorder([[1, 2, 2], [2, 3, 2]], 0, 1, 3) == [[1, 3, 3], [2, 3, 3]]


def test_example3():
    assert Solution1034_ColoringABorder_Approach2().colorBorder([[1, 1, 1], [1, 1, 1], [1, 1, 1]], 1, 1, 2) == [[2, 2, 2], [2, 1, 2], [2, 2, 2]]
