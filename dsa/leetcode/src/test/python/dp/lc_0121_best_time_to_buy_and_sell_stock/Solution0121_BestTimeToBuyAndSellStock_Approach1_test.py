import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0121_best_time_to_buy_and_sell_stock/python'))

import pytest

from Solution0121_BestTimeToBuyAndSellStock_Approach1 import Solution0121_BestTimeToBuyAndSellStock_Approach1


def test_example1():
    assert Solution0121_BestTimeToBuyAndSellStock_Approach1().maxProfit([7, 1, 5, 3, 6, 4]) == 5


def test_example2():
    assert Solution0121_BestTimeToBuyAndSellStock_Approach1().maxProfit([7, 6, 4, 3, 1]) == 0
