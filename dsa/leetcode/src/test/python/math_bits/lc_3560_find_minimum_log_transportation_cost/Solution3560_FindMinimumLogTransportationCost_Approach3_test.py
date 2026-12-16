import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3560_find_minimum_log_transportation_cost/python'))

import pytest

from Solution3560_FindMinimumLogTransportationCost_Approach3 import Solution3560_FindMinimumLogTransportationCost_Approach3


def test_example1():
    assert Solution3560_FindMinimumLogTransportationCost_Approach3().minCuttingCost(6, 5, 5) == 5


def test_example2():
    assert Solution3560_FindMinimumLogTransportationCost_Approach3().minCuttingCost(4, 4, 6) == 0
