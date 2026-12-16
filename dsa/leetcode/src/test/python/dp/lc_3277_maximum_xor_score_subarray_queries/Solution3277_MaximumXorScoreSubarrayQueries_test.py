import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3277_maximum_xor_score_subarray_queries/python'))

import pytest

from Solution3277_MaximumXorScoreSubarrayQueries import Solution3277_MaximumXorScoreSubarrayQueries


def test_example1():
    assert Solution3277_MaximumXorScoreSubarrayQueries().maximumSubarrayXor([2, 8, 4, 32, 16, 1], [[0, 2], [1, 4], [0, 5]]) == [12, 60, 60]


def test_example2():
    assert Solution3277_MaximumXorScoreSubarrayQueries().maximumSubarrayXor([0, 7, 3, 2, 8, 5, 1], [[0, 3], [1, 5], [2, 4], [2, 6], [5, 6]]) == [7, 14, 11, 14, 5]
