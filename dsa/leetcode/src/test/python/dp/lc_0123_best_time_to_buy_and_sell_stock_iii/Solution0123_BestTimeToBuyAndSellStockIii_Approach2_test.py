import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0123_best_time_to_buy_and_sell_stock_iii/python'))

import pytest

from Solution0123_BestTimeToBuyAndSellStockIii_Approach2 import Solution0123_BestTimeToBuyAndSellStockIii_Approach2


def test_example1():
    assert Solution0123_BestTimeToBuyAndSellStockIii_Approach2().maxProfit([3, 3, 5, 0, 0, 3, 1, 4]) == 6


def test_example2():
    assert Solution0123_BestTimeToBuyAndSellStockIii_Approach2().maxProfit([1, 2, 3, 4, 5]) == 4


def test_example3():
    assert Solution0123_BestTimeToBuyAndSellStockIii_Approach2().maxProfit([7, 6, 4, 3, 1]) == 0
