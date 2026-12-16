import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2463_minimum_total_distance_traveled/python'))

import pytest

from Solution2463_MinimumTotalDistanceTraveled_Approach1 import Solution2463_MinimumTotalDistanceTraveled_Approach1


def test_example1():
    assert Solution2463_MinimumTotalDistanceTraveled_Approach1().minimumTotalDistance([0, 4, 6], [[2, 2], [6, 2]]) == 4


def test_example2():
    assert Solution2463_MinimumTotalDistanceTraveled_Approach1().minimumTotalDistance([1, -1], [[-2, 1], [2, 1]]) == 2
