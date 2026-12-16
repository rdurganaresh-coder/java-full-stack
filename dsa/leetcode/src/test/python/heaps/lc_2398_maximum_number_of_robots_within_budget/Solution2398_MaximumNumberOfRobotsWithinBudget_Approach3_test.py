import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2398_maximum_number_of_robots_within_budget/python'))

import pytest

from Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3 import Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3


def test_example1():
    assert Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3().maximumRobots([3, 6, 1, 3, 4], [2, 1, 3, 4, 5], 25) == 3


def test_example2():
    assert Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3().maximumRobots([11, 12, 19], [10, 8, 7], 19) == 0
