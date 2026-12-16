import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2750_ways_to_split_array_into_good_subarrays/python'))

import pytest

from Solution2750_WaysToSplitArrayIntoGoodSubarrays import Solution2750_WaysToSplitArrayIntoGoodSubarrays


def test_example1():
    assert Solution2750_WaysToSplitArrayIntoGoodSubarrays().numberOfGoodSubarraySplits([0, 1, 0, 0, 1]) == 3


def test_example2():
    assert Solution2750_WaysToSplitArrayIntoGoodSubarrays().numberOfGoodSubarraySplits([0, 1, 0]) == 1
