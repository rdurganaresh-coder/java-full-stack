import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1488_avoid_flood_in_the_city/python'))

import pytest

from Solution1488_AvoidFloodInTheCity_Approach1 import Solution1488_AvoidFloodInTheCity_Approach1


def test_example1():
    assert Solution1488_AvoidFloodInTheCity_Approach1().avoidFlood([1, 2, 3, 4]) == [-1, -1, -1, -1]


def test_example2():
    assert Solution1488_AvoidFloodInTheCity_Approach1().avoidFlood([1, 2, 0, 0, 2, 1]) == [-1, -1, 2, 1, -1, -1]


def test_example3():
    assert Solution1488_AvoidFloodInTheCity_Approach1().avoidFlood([1, 2, 0, 1, 2]) == []
