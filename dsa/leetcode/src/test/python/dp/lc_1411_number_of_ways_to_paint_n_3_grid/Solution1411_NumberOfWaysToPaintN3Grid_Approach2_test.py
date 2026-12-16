import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1411_number_of_ways_to_paint_n_3_grid/python'))

import pytest

from Solution1411_NumberOfWaysToPaintN3Grid_Approach2 import Solution1411_NumberOfWaysToPaintN3Grid_Approach2


def test_example1():
    assert Solution1411_NumberOfWaysToPaintN3Grid_Approach2().numOfWays(1) == 12


def test_example2():
    assert Solution1411_NumberOfWaysToPaintN3Grid_Approach2().numOfWays(5000) == 30228214
