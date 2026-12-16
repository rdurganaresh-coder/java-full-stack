import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3013_divide_an_array_into_subarrays_with_minimum_cost_ii/python'))

import pytest

from Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1 import Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1


def test_example1():
    assert Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1().minimumCost([1, 3, 2, 6, 4, 2], 3, 3) == 5


def test_example2():
    assert Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1().minimumCost([10, 1, 2, 2, 2, 1], 4, 3) == 15


def test_example3():
    assert Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1().minimumCost([10, 8, 18, 9], 3, 1) == 36
