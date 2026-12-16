import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1712_ways_to_split_array_into_three_subarrays/python'))

import pytest

from Solution1712_WaysToSplitArrayIntoThreeSubarrays import Solution1712_WaysToSplitArrayIntoThreeSubarrays


def test_example1():
    assert Solution1712_WaysToSplitArrayIntoThreeSubarrays().waysToSplit([1, 1, 1]) == 1


def test_example2():
    assert Solution1712_WaysToSplitArrayIntoThreeSubarrays().waysToSplit([1, 2, 2, 2, 5, 0]) == 3


def test_example3():
    assert Solution1712_WaysToSplitArrayIntoThreeSubarrays().waysToSplit([3, 2, 1]) == 0
