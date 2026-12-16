import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3562_maximum_profit_from_trading_stocks_with_discounts/python'))

import pytest

from Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3 import Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3


def test_example1():
    assert Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3().maxProfit(2, [1, 2], [4, 3], [[1, 2]], 3) == 5


def test_example2():
    assert Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3().maxProfit(2, [3, 4], [5, 8], [[1, 2]], 4) == 4


def test_example3():
    assert Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3().maxProfit(3, [4, 6, 8], [7, 9, 11], [[1, 2], [1, 3]], 10) == 10


def test_example4():
    assert Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3().maxProfit(3, [5, 2, 3], [8, 5, 6], [[1, 2], [2, 3]], 7) == 12
