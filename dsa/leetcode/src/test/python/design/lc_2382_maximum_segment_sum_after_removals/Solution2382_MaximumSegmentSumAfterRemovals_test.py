import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/design/lc_2382_maximum_segment_sum_after_removals/python'))

import pytest

from Solution2382_MaximumSegmentSumAfterRemovals import Solution2382_MaximumSegmentSumAfterRemovals


def test_example1():
    assert Solution2382_MaximumSegmentSumAfterRemovals().maximumSegmentSum([1, 2, 5, 6, 1], [0, 3, 2, 4, 1]) == [14, 7, 2, 2, 0]


def test_example2():
    assert Solution2382_MaximumSegmentSumAfterRemovals().maximumSegmentSum([3, 2, 11, 1], [3, 2, 1, 0]) == [16, 5, 3, 0]
