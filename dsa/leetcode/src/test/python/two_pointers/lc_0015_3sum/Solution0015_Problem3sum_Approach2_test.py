import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0015_3sum/python'))

import pytest

from Solution0015_Problem3sum_Approach2 import Solution0015_Problem3sum_Approach2


def test_example1():
    assert Solution0015_Problem3sum_Approach2().threeSum([-1, 0, 1, 2, -1, -4]) == [[-1, -1, 2], [-1, 0, 1]]


def test_example2():
    assert Solution0015_Problem3sum_Approach2().threeSum([0, 1, 1]) == []


def test_example3():
    assert Solution0015_Problem3sum_Approach2().threeSum([0, 0, 0]) == [[0, 0, 0]]
