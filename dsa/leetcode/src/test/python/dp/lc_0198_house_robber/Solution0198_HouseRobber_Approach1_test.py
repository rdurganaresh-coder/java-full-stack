import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0198_house_robber/python'))

import pytest

from Solution0198_HouseRobber_Approach1 import Solution0198_HouseRobber_Approach1


def test_example1():
    assert Solution0198_HouseRobber_Approach1().rob([1, 2, 3, 1]) == 4


def test_example2():
    assert Solution0198_HouseRobber_Approach1().rob([2, 7, 9, 3, 1]) == 12
