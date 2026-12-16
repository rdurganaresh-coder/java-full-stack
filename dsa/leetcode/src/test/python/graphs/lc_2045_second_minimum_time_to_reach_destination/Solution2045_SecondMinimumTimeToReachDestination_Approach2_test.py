import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2045_second_minimum_time_to_reach_destination/python'))

import pytest

from Solution2045_SecondMinimumTimeToReachDestination_Approach2 import Solution2045_SecondMinimumTimeToReachDestination_Approach2


def test_example1():
    assert Solution2045_SecondMinimumTimeToReachDestination_Approach2().secondMinimum(5, [[1, 2], [1, 3], [1, 4], [3, 4], [4, 5]], 3, 5) == 13


def test_example2():
    assert Solution2045_SecondMinimumTimeToReachDestination_Approach2().secondMinimum(2, [[1, 2]], 3, 2) == 11
