import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2412_minimum_money_required_before_transactions/python'))

import pytest

from Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1 import Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1


def test_example1():
    assert Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1().minimumMoney([[2, 1], [5, 0], [4, 2]]) == 10


def test_example2():
    assert Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1().minimumMoney([[3, 0], [0, 3]]) == 3
