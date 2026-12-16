import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0417_pacific_atlantic_water_flow/python'))

import pytest

from Solution0417_PacificAtlanticWaterFlow_Approach2 import Solution0417_PacificAtlanticWaterFlow_Approach2


def test_example1():
    assert Solution0417_PacificAtlanticWaterFlow_Approach2().pacificAtlantic([[1, 2, 2, 3, 5], [3, 2, 3, 4, 4], [2, 4, 5, 3, 1], [6, 7, 1, 4, 5], [5, 1, 1, 2, 4]]) == [[0, 4], [1, 3], [1, 4], [2, 2], [3, 0], [3, 1], [4, 0]]


def test_example2():
    assert Solution0417_PacificAtlanticWaterFlow_Approach2().pacificAtlantic([[1]]) == [[0, 0]]
