import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1648_sell_diminishing_valued_colored_balls/python'))

import pytest

from Solution1648_SellDiminishingValuedColoredBalls import Solution1648_SellDiminishingValuedColoredBalls


def test_example1():
    assert Solution1648_SellDiminishingValuedColoredBalls().maxProfit([2, 5], 4) == 14


def test_example2():
    assert Solution1648_SellDiminishingValuedColoredBalls().maxProfit([3, 5], 6) == 19
