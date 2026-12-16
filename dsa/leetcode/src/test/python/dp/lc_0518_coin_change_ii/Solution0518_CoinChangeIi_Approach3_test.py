import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0518_coin_change_ii/python'))

import pytest

from Solution0518_CoinChangeIi_Approach3 import Solution0518_CoinChangeIi_Approach3


def test_example1():
    assert Solution0518_CoinChangeIi_Approach3().change(5, [1, 2, 5]) == 4


def test_example2():
    assert Solution0518_CoinChangeIi_Approach3().change(3, [2]) == 0


def test_example3():
    assert Solution0518_CoinChangeIi_Approach3().change(10, [10]) == 1
