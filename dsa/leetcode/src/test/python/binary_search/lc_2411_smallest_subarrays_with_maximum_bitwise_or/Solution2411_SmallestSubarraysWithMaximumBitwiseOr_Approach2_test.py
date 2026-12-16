import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2411_smallest_subarrays_with_maximum_bitwise_or/python'))

import pytest

from Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2 import Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2


def test_example1():
    assert Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2().smallestSubarrays([1, 0, 2, 1, 3]) == [3, 3, 2, 2, 1]


def test_example2():
    assert Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2().smallestSubarrays([1, 2]) == [2, 1]
