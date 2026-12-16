import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1787_make_the_xor_of_all_segments_equal_to_zero/python'))

import pytest

from Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2 import Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2


def test_example1():
    assert Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2().minChanges([1, 2, 0, 3, 0], 1) == 3


def test_example2():
    assert Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2().minChanges([3, 4, 5, 2, 1, 7, 3, 4, 7], 3) == 3


def test_example3():
    assert Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2().minChanges([1, 2, 4, 1, 2, 5, 1, 2, 6], 3) == 3
