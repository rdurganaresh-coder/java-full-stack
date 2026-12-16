import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2871_split_array_into_maximum_number_of_subarrays/python'))

import pytest

from Solution2871_SplitArrayIntoMaximumNumberOfSubarrays import Solution2871_SplitArrayIntoMaximumNumberOfSubarrays


def test_example1():
    assert Solution2871_SplitArrayIntoMaximumNumberOfSubarrays().maxSubarrays([1, 0, 2, 0, 1, 2]) == 3


def test_example2():
    assert Solution2871_SplitArrayIntoMaximumNumberOfSubarrays().maxSubarrays([5, 7, 1, 3]) == 1
