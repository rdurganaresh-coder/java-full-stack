import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1716_calculate_money_in_leetcode_bank/python'))

import pytest

from Solution1716_CalculateMoneyInLeetcodeBank_Approach1 import Solution1716_CalculateMoneyInLeetcodeBank_Approach1


def test_example1():
    assert Solution1716_CalculateMoneyInLeetcodeBank_Approach1().totalMoney(4) == 10


def test_example2():
    assert Solution1716_CalculateMoneyInLeetcodeBank_Approach1().totalMoney(10) == 37


def test_example3():
    assert Solution1716_CalculateMoneyInLeetcodeBank_Approach1().totalMoney(20) == 96
