import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0849_maximize_distance_to_closest_person/python'))

import pytest

from Solution0849_MaximizeDistanceToClosestPerson_Approach2 import Solution0849_MaximizeDistanceToClosestPerson_Approach2


def test_example1():
    assert Solution0849_MaximizeDistanceToClosestPerson_Approach2().maxDistToClosest([1, 0, 0, 0, 1, 0, 1]) == 2


def test_example2():
    assert Solution0849_MaximizeDistanceToClosestPerson_Approach2().maxDistToClosest([1, 0, 0, 0]) == 3


def test_example3():
    assert Solution0849_MaximizeDistanceToClosestPerson_Approach2().maxDistToClosest([0, 1]) == 1
