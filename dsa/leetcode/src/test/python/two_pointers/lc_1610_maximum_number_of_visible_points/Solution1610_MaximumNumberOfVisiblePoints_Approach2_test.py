import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1610_maximum_number_of_visible_points/python'))

import pytest

from Solution1610_MaximumNumberOfVisiblePoints_Approach2 import Solution1610_MaximumNumberOfVisiblePoints_Approach2


def test_example1():
    assert Solution1610_MaximumNumberOfVisiblePoints_Approach2().visiblePoints([[2, 1], [2, 2], [3, 3]], 90, [1, 1]) == 3


def test_example2():
    assert Solution1610_MaximumNumberOfVisiblePoints_Approach2().visiblePoints([[2, 1], [2, 2], [3, 4], [1, 1]], 90, [1, 1]) == 4


def test_example3():
    assert Solution1610_MaximumNumberOfVisiblePoints_Approach2().visiblePoints([[1, 0], [2, 1]], 13, [1, 1]) == 1
