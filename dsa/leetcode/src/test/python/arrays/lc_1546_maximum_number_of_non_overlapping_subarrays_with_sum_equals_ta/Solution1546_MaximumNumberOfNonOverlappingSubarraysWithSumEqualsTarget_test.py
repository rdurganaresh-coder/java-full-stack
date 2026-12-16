import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1546_maximum_number_of_non_overlapping_subarrays_with_sum_equals_ta/python'))

import pytest

from Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget import Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget


def test_example1():
    assert Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget().maxNonOverlapping([1, 1, 1, 1, 1], 2) == 2


def test_example2():
    assert Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget().maxNonOverlapping([-1, 3, 5, 1, 4, 2, -9], 6) == 2
