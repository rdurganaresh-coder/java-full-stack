import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3473_sum_of_k_subarrays_with_length_at_least_m/python'))

import pytest

from Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1 import Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1


def test_example1():
    assert Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1().maxSum([1, 2, -1, 3, 3, 4], 2, 2) == 13


def test_example2():
    assert Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1().maxSum([-10, 3, -1, -2], 4, 1) == -10
