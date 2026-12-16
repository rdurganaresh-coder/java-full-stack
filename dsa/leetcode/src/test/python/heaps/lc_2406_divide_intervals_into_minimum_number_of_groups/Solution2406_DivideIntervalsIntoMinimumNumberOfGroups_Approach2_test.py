import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2406_divide_intervals_into_minimum_number_of_groups/python'))

import pytest

from Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2 import Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2


def test_example1():
    assert Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2().minGroups([[5, 10], [6, 8], [1, 5], [2, 3], [1, 10]]) == 3


def test_example2():
    assert Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach2().minGroups([[1, 3], [5, 6], [8, 10], [11, 13]]) == 1
