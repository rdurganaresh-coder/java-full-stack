import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2288_apply_discount_to_prices/python'))

import pytest

from Solution2288_ApplyDiscountToPrices import Solution2288_ApplyDiscountToPrices


def test_example1():
    assert Solution2288_ApplyDiscountToPrices().discountPrices('there are $1 $2 and 5$ candies in the shop', 50) == 'there are $0.50 $1.00 and 5$ candies in the shop'


def test_example2():
    assert Solution2288_ApplyDiscountToPrices().discountPrices('1 2 $3 4 $5 $6 7 8$ $9 $10$', 100) == '1 2 $0.00 4 $0.00 $0.00 7 8$ $0.00 $10$'
