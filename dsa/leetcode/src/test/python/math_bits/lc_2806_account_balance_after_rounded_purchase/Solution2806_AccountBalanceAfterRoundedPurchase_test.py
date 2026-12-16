import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2806_account_balance_after_rounded_purchase/python'))

import pytest

from Solution2806_AccountBalanceAfterRoundedPurchase import Solution2806_AccountBalanceAfterRoundedPurchase


def test_example1():
    assert Solution2806_AccountBalanceAfterRoundedPurchase().accountBalanceAfterPurchase(9) == 90


def test_example2():
    assert Solution2806_AccountBalanceAfterRoundedPurchase().accountBalanceAfterPurchase(15) == 80


def test_example3():
    assert Solution2806_AccountBalanceAfterRoundedPurchase().accountBalanceAfterPurchase(10) == 90
