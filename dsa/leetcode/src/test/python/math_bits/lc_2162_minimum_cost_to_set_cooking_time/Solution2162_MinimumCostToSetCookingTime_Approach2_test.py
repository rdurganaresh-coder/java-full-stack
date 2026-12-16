import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2162_minimum_cost_to_set_cooking_time/python'))

import pytest

from Solution2162_MinimumCostToSetCookingTime_Approach2 import Solution2162_MinimumCostToSetCookingTime_Approach2


def test_example1():
    assert Solution2162_MinimumCostToSetCookingTime_Approach2().minCostSetTime(1, 2, 1, 600) == 6


def test_example2():
    assert Solution2162_MinimumCostToSetCookingTime_Approach2().minCostSetTime(0, 1, 2, 76) == 6
