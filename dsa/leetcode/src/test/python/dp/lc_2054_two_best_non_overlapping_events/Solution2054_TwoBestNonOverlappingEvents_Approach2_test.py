import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2054_two_best_non_overlapping_events/python'))

import pytest

from Solution2054_TwoBestNonOverlappingEvents_Approach2 import Solution2054_TwoBestNonOverlappingEvents_Approach2


def test_example1():
    assert Solution2054_TwoBestNonOverlappingEvents_Approach2().maxTwoEvents([[1, 3, 2], [4, 5, 2], [2, 4, 3]]) == 4


def test_example2():
    assert Solution2054_TwoBestNonOverlappingEvents_Approach2().maxTwoEvents([[1, 3, 2], [4, 5, 2], [1, 5, 5]]) == 5


def test_example3():
    assert Solution2054_TwoBestNonOverlappingEvents_Approach2().maxTwoEvents([[1, 5, 3], [1, 5, 1], [6, 6, 5]]) == 8
