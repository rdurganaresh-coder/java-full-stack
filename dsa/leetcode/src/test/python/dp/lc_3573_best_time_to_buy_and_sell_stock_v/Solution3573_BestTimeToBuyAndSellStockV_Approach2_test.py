import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3573_best_time_to_buy_and_sell_stock_v/python'))

import pytest

from Solution3573_BestTimeToBuyAndSellStockV_Approach2 import Solution3573_BestTimeToBuyAndSellStockV_Approach2


def test_example1():
    assert Solution3573_BestTimeToBuyAndSellStockV_Approach2().maximumProfit([1, 7, 9, 8, 2], 2) == 14


def test_example2():
    assert Solution3573_BestTimeToBuyAndSellStockV_Approach2().maximumProfit([12, 16, 19, 19, 8, 1, 19, 13, 9], 3) == 36
