import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1260_shift_2d_grid/python'))

import pytest

from Solution1260_Shift2dGrid_Approach2 import Solution1260_Shift2dGrid_Approach2


def test_example1():
    assert Solution1260_Shift2dGrid_Approach2().shiftGrid([[1, 2, 3], [4, 5, 6], [7, 8, 9]], 1) == [[9, 1, 2], [3, 4, 5], [6, 7, 8]]


def test_example2():
    assert Solution1260_Shift2dGrid_Approach2().shiftGrid([[3, 8, 1, 9], [19, 7, 2, 5], [4, 6, 11, 10], [12, 0, 21, 13]], 4) == [[12, 0, 21, 13], [3, 8, 1, 9], [19, 7, 2, 5], [4, 6, 11, 10]]


def test_example3():
    assert Solution1260_Shift2dGrid_Approach2().shiftGrid([[1, 2, 3], [4, 5, 6], [7, 8, 9]], 9) == [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
