import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3418_maximum_amount_of_money_robot_can_earn/python'))

import pytest

from Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3 import Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3


def test_example1():
    assert Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3().maximumAmount([[0, 1, -1], [1, -2, 3], [2, -3, 4]]) == 8


def test_example2():
    assert Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3().maximumAmount([[10, 10, 10], [10, 10, 10]]) == 40
