import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0122_best_time_to_buy_and_sell_stock_ii/python'))

import pytest

from Solution0122_BestTimeToBuyAndSellStockIi_Approach2 import Solution0122_BestTimeToBuyAndSellStockIi_Approach2


def test_example1():
    assert Solution0122_BestTimeToBuyAndSellStockIi_Approach2().maxProfit([7, 1, 5, 3, 6, 4]) == 7


def test_example2():
    assert Solution0122_BestTimeToBuyAndSellStockIi_Approach2().maxProfit([1, 2, 3, 4, 5]) == 4


def test_example3():
    assert Solution0122_BestTimeToBuyAndSellStockIi_Approach2().maxProfit([7, 6, 4, 3, 1]) == 0
