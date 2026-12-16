import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3429_paint_house_iv/python'))

import pytest

from Solution3429_PaintHouseIv_Approach2 import Solution3429_PaintHouseIv_Approach2


def test_example1():
    assert Solution3429_PaintHouseIv_Approach2().minCost(4, [[3, 5, 7], [6, 2, 9], [4, 8, 1], [7, 3, 5]]) == 9


def test_example2():
    assert Solution3429_PaintHouseIv_Approach2().minCost(6, [[2, 4, 6], [5, 3, 8], [7, 1, 9], [4, 6, 2], [3, 5, 7], [8, 2, 4]]) == 18
