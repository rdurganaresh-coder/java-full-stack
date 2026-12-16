import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0309_best_time_to_buy_and_sell_stock_with_cooldown/python'))

import pytest

from Solution0309_BestTimeToBuyAndSellStockWithCooldown import Solution0309_BestTimeToBuyAndSellStockWithCooldown


def test_example1():
    assert Solution0309_BestTimeToBuyAndSellStockWithCooldown().maxProfit([1, 2, 3, 0, 2]) == 3


def test_example2():
    assert Solution0309_BestTimeToBuyAndSellStockWithCooldown().maxProfit([1]) == 0
