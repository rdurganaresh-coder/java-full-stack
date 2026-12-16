import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2167_minimum_time_to_remove_all_cars_containing_illegal_goods/python'))

import pytest

from Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2 import Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2


def test_example1():
    assert Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2().minimumTime('1100101') == 5


def test_example2():
    assert Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2().minimumTime('0010') == 2
