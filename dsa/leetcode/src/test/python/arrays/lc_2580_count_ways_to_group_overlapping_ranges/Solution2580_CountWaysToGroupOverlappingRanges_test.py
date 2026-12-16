import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2580_count_ways_to_group_overlapping_ranges/python'))

import pytest

from Solution2580_CountWaysToGroupOverlappingRanges import Solution2580_CountWaysToGroupOverlappingRanges


def test_example1():
    assert Solution2580_CountWaysToGroupOverlappingRanges().countWays([[6, 10], [5, 15]]) == 2


def test_example2():
    assert Solution2580_CountWaysToGroupOverlappingRanges().countWays([[1, 3], [10, 20], [2, 5], [4, 8]]) == 4
