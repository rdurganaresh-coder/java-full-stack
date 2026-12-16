import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3414_maximum_score_of_non_overlapping_intervals/python'))

import pytest

from Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3 import Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3


def test_example1():
    assert Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3().maximumWeight([[1, 3, 2], [4, 5, 2], [1, 5, 5], [6, 9, 3], [6, 7, 1], [8, 9, 1]]) == [2, 3]


def test_example2():
    assert Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach3().maximumWeight([[5, 8, 1], [6, 7, 7], [4, 7, 3], [9, 10, 6], [7, 8, 2], [11, 14, 3], [3, 5, 5]]) == [1, 3, 5, 6]
