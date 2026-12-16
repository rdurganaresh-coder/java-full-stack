import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1568_minimum_number_of_days_to_disconnect_island/python'))

import pytest

from Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1 import Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1


def test_example1():
    assert Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1().minDays([[0, 1, 1, 0], [0, 1, 1, 0], [0, 0, 0, 0]]) == 2


def test_example2():
    assert Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1().minDays([[1, 1]]) == 2
