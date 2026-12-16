import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1878_get_biggest_three_rhombus_sums_in_a_grid/python'))

import pytest

from Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2 import Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2


def test_example1():
    assert Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2().getBiggestThree([[3, 4, 5, 1, 3], [3, 3, 4, 2, 3], [20, 30, 200, 40, 10], [1, 5, 5, 4, 1], [4, 3, 2, 2, 5]]) == [228, 216, 211]


def test_example2():
    assert Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2().getBiggestThree([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == [20, 9, 8]


def test_example3():
    assert Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2().getBiggestThree([[7, 7, 7]]) == [7]
