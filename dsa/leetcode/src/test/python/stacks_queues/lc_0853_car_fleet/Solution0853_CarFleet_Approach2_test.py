import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0853_car_fleet/python'))

import pytest

from Solution0853_CarFleet_Approach2 import Solution0853_CarFleet_Approach2


def test_example1():
    assert Solution0853_CarFleet_Approach2().carFleet(12, [10, 8, 0, 5, 3], [2, 4, 1, 1, 3]) == 3


def test_example2():
    assert Solution0853_CarFleet_Approach2().carFleet(10, [3], [3]) == 1


def test_example3():
    assert Solution0853_CarFleet_Approach2().carFleet(100, [0, 2, 4], [4, 2, 1]) == 1
