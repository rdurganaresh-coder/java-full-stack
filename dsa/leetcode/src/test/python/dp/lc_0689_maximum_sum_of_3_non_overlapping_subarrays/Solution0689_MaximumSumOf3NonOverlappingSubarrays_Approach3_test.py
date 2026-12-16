import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0689_maximum_sum_of_3_non_overlapping_subarrays/python'))

import pytest

from Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3 import Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3


def test_example1():
    assert Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3().maxSumOfThreeSubarrays([1, 2, 1, 2, 6, 7, 5, 1], 2) == [0, 3, 5]


def test_example2():
    assert Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3().maxSumOfThreeSubarrays([1, 2, 1, 2, 1, 2, 1, 2, 1], 2) == [0, 2, 4]
