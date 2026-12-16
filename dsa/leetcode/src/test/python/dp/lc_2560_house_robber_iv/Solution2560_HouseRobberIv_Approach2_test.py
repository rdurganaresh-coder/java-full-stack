import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2560_house_robber_iv/python'))

import pytest

from Solution2560_HouseRobberIv_Approach2 import Solution2560_HouseRobberIv_Approach2


def test_example1():
    assert Solution2560_HouseRobberIv_Approach2().minCapability([2, 3, 5, 9], 2) == 5


def test_example2():
    assert Solution2560_HouseRobberIv_Approach2().minCapability([2, 7, 9, 3, 1], 2) == 2
