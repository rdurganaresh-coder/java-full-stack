import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2591_distribute_money_to_maximum_children/python'))

import pytest

from Solution2591_DistributeMoneyToMaximumChildren import Solution2591_DistributeMoneyToMaximumChildren


def test_example1():
    assert Solution2591_DistributeMoneyToMaximumChildren().distMoney(20, 3) == 1


def test_example2():
    assert Solution2591_DistributeMoneyToMaximumChildren().distMoney(16, 2) == 2
