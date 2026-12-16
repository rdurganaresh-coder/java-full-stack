import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1475_final_prices_with_a_special_discount_in_a_shop/python'))

import pytest

from Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1 import Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1


def test_example1():
    assert Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1().finalPrices([8, 4, 6, 2, 3]) == [4, 2, 4, 2, 3]


def test_example2():
    assert Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1().finalPrices([1, 2, 3, 4, 5]) == [1, 2, 3, 4, 5]


def test_example3():
    assert Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1().finalPrices([10, 1, 1, 6]) == [9, 0, 1, 6]
