import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3500_minimum_cost_to_divide_array_into_subarrays/python'))

import pytest

from Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3 import Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3


def test_example1():
    assert Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3().minimumCost([3, 1, 4], [4, 6, 6], 1) == 110


def test_example2():
    assert Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3().minimumCost([4, 8, 5, 1, 14, 2, 2, 12, 1], [7, 2, 8, 4, 2, 2, 1, 1, 2], 7) == 985
