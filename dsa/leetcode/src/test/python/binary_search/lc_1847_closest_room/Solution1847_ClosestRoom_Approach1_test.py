import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1847_closest_room/python'))

import pytest

from Solution1847_ClosestRoom_Approach1 import Solution1847_ClosestRoom_Approach1


def test_example1():
    assert Solution1847_ClosestRoom_Approach1().closestRoom([[2, 2], [1, 2], [3, 2]], [[3, 1], [3, 3], [5, 2]]) == [3, -1, 3]


def test_example2():
    assert Solution1847_ClosestRoom_Approach1().closestRoom([[1, 4], [2, 3], [3, 5], [4, 1], [5, 2]], [[2, 3], [2, 4], [2, 5]]) == [2, 1, 3]
