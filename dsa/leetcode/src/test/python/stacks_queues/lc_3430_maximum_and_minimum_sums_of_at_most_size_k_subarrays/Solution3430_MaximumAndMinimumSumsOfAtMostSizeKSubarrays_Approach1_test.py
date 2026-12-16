import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays/python'))

import pytest

from Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1 import Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1


def test_example1():
    assert Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1().minMaxSubarraySum([1, 2, 3], 2) == 20


def test_example2():
    assert Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1().minMaxSubarraySum([1, -3, 1], 2) == -6
