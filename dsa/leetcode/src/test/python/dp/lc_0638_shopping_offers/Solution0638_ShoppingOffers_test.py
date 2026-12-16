import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0638_shopping_offers/python'))

import pytest

from Solution0638_ShoppingOffers import Solution0638_ShoppingOffers


def test_example1():
    assert Solution0638_ShoppingOffers().shoppingOffers([2, 5], [[3, 0, 5], [1, 2, 10]], [3, 2]) == 14


def test_example2():
    assert Solution0638_ShoppingOffers().shoppingOffers([2, 3, 4], [[1, 1, 0, 4], [2, 2, 1, 9]], [1, 2, 1]) == 11
