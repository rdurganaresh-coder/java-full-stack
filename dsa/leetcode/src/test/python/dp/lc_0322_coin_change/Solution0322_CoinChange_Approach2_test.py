import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0322_coin_change/python'))

import pytest

from Solution0322_CoinChange_Approach2 import Solution0322_CoinChange_Approach2


def test_example1():
    assert Solution0322_CoinChange_Approach2().coinChange([1, 2, 5], 11) == 3


def test_example2():
    assert Solution0322_CoinChange_Approach2().coinChange([2], 3) == -1


def test_example3():
    assert Solution0322_CoinChange_Approach2().coinChange([1], 0) == 0
