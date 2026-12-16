import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2461_maximum_sum_of_distinct_subarrays_with_length_k/python'))

import pytest

from Solution2461_MaximumSumOfDistinctSubarraysWithLengthK import Solution2461_MaximumSumOfDistinctSubarraysWithLengthK


def test_example1():
    assert Solution2461_MaximumSumOfDistinctSubarraysWithLengthK().maximumSubarraySum([1, 5, 4, 2, 9, 9, 9], 3) == 15


def test_example2():
    assert Solution2461_MaximumSumOfDistinctSubarraysWithLengthK().maximumSubarraySum([4, 4, 4], 3) == 0
