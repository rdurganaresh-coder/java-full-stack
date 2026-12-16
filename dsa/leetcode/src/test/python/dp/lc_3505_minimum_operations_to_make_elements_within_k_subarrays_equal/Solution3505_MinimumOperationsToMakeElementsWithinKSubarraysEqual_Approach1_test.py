import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3505_minimum_operations_to_make_elements_within_k_subarrays_equal/python'))

import pytest

from Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1 import Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1


def test_example1():
    assert Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1().minOperations([5, -2, 1, 3, 7, 3, 6, 4, -1], 3, 2) == 8


def test_example2():
    assert Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1().minOperations([9, -2, -2, -2, 1, 5], 2, 2) == 3
