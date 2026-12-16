import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3030_find_the_grid_of_region_average/python'))

import pytest

from Solution3030_FindTheGridOfRegionAverage_Approach1 import Solution3030_FindTheGridOfRegionAverage_Approach1


def test_example1():
    assert Solution3030_FindTheGridOfRegionAverage_Approach1().resultGrid([[5, 6, 7, 10], [8, 9, 10, 10], [11, 12, 13, 10]], 3) == [[9, 9, 9, 9], [9, 9, 9, 9], [9, 9, 9, 9]]


def test_example2():
    assert Solution3030_FindTheGridOfRegionAverage_Approach1().resultGrid([[10, 20, 30], [15, 25, 35], [20, 30, 40], [25, 35, 45]], 12) == [[25, 25, 25], [27, 27, 27], [27, 27, 27], [30, 30, 30]]


def test_example3():
    assert Solution3030_FindTheGridOfRegionAverage_Approach1().resultGrid([[5, 6, 7], [8, 9, 10], [11, 12, 13]], 1) == [[5, 6, 7], [8, 9, 10], [11, 12, 13]]
