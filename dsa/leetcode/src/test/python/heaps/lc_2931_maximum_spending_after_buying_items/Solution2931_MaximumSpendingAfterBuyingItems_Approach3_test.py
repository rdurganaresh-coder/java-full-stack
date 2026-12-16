import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2931_maximum_spending_after_buying_items/python'))

import pytest

from Solution2931_MaximumSpendingAfterBuyingItems_Approach3 import Solution2931_MaximumSpendingAfterBuyingItems_Approach3


def test_example1():
    assert Solution2931_MaximumSpendingAfterBuyingItems_Approach3().maxSpending([[8, 5, 2], [6, 4, 1], [9, 7, 3]]) == 285


def test_example2():
    assert Solution2931_MaximumSpendingAfterBuyingItems_Approach3().maxSpending([[10, 8, 6, 4, 2], [9, 7, 5, 3, 2]]) == 386
