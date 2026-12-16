import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3592_inverse_coin_change/python'))

import pytest

from Solution3592_InverseCoinChange_Approach2 import Solution3592_InverseCoinChange_Approach2


def test_example1():
    assert Solution3592_InverseCoinChange_Approach2().findCoins([0, 1, 0, 2, 0, 3, 0, 4, 0, 5]) == [2, 4, 6]


def test_example2():
    assert Solution3592_InverseCoinChange_Approach2().findCoins([1, 2, 2, 3, 4]) == [1, 2, 5]


def test_example3():
    assert Solution3592_InverseCoinChange_Approach2().findCoins([1, 2, 3, 4, 15]) == []
