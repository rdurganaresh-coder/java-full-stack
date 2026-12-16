import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1031_maximum_sum_of_two_non_overlapping_subarrays/python'))

import pytest

from Solution1031_MaximumSumOfTwoNonOverlappingSubarrays import Solution1031_MaximumSumOfTwoNonOverlappingSubarrays


def test_example1():
    assert Solution1031_MaximumSumOfTwoNonOverlappingSubarrays().maxSumTwoNoOverlap([0, 6, 5, 2, 2, 5, 1, 9, 4], 1, 2) == 20


def test_example2():
    assert Solution1031_MaximumSumOfTwoNonOverlappingSubarrays().maxSumTwoNoOverlap([3, 8, 1, 3, 2, 1, 8, 9, 0], 3, 2) == 29


def test_example3():
    assert Solution1031_MaximumSumOfTwoNonOverlappingSubarrays().maxSumTwoNoOverlap([2, 1, 5, 6, 0, 9, 5, 0, 3, 8], 4, 3) == 31
