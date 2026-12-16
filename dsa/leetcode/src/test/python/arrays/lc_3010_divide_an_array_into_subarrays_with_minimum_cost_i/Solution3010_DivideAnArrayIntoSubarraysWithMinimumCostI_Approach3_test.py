import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3010_divide_an_array_into_subarrays_with_minimum_cost_i/python'))

import pytest

from Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3 import Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3


def test_example1():
    assert Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3().minimumCost([1, 2, 3, 12]) == 6


def test_example2():
    assert Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3().minimumCost([5, 4, 3]) == 12


def test_example3():
    assert Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3().minimumCost([10, 3, 1, 1]) == 12
