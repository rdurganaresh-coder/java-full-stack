import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0213_house_robber_ii/python'))

import pytest

from Solution0213_HouseRobberIi_Approach3 import Solution0213_HouseRobberIi_Approach3


def test_example1():
    assert Solution0213_HouseRobberIi_Approach3().rob([2, 3, 2]) == 3


def test_example2():
    assert Solution0213_HouseRobberIi_Approach3().rob([1, 2, 3, 1]) == 4


def test_example3():
    assert Solution0213_HouseRobberIi_Approach3().rob([1, 2, 3]) == 3
