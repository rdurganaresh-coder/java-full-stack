import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3000_maximum_area_of_longest_diagonal_rectangle/python'))

import pytest

from Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2 import Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2


def test_example1():
    assert Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2().areaOfMaxDiagonal([[9, 3], [8, 6]]) == 48


def test_example2():
    assert Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2().areaOfMaxDiagonal([[3, 4], [4, 3]]) == 12
