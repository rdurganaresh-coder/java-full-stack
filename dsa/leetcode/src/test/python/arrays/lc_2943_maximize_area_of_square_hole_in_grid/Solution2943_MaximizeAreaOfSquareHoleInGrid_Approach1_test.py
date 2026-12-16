import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2943_maximize_area_of_square_hole_in_grid/python'))

import pytest

from Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1 import Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1


def test_example1():
    assert Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1().maximizeSquareHoleArea(2, 1, [2, 3], [2]) == 4


def test_example2():
    assert Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1().maximizeSquareHoleArea(1, 1, [2], [2]) == 4


def test_example3():
    assert Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1().maximizeSquareHoleArea(2, 3, [2, 3], [2, 4]) == 4
