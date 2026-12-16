import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0435_non_overlapping_intervals/python'))

import pytest

from Solution0435_NonOverlappingIntervals_Approach1 import Solution0435_NonOverlappingIntervals_Approach1


def test_example1():
    assert Solution0435_NonOverlappingIntervals_Approach1().eraseOverlapIntervals([[1, 2], [2, 3], [3, 4], [1, 3]]) == 1


def test_example2():
    assert Solution0435_NonOverlappingIntervals_Approach1().eraseOverlapIntervals([[1, 2], [1, 2], [1, 2]]) == 2


def test_example3():
    assert Solution0435_NonOverlappingIntervals_Approach1().eraseOverlapIntervals([[1, 2], [2, 3]]) == 0
