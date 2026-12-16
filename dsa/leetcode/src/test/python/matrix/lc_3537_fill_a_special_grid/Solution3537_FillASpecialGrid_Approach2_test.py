import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3537_fill_a_special_grid/python'))

import pytest

from Solution3537_FillASpecialGrid_Approach2 import Solution3537_FillASpecialGrid_Approach2


def test_example1():
    assert Solution3537_FillASpecialGrid_Approach2().specialGrid(0) == [[0]]


def test_example2():
    assert Solution3537_FillASpecialGrid_Approach2().specialGrid(1) == [[3, 0], [2, 1]]


def test_example3():
    assert Solution3537_FillASpecialGrid_Approach2().specialGrid(2) == [[15, 12, 3, 0], [14, 13, 2, 1], [11, 8, 7, 4], [10, 9, 6, 5]]
