import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2144_minimum_cost_of_buying_candies_with_discount/python'))

import pytest

from Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1 import Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1


def test_example1():
    assert Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1().minimumCost([1, 2, 3]) == 5


def test_example2():
    assert Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1().minimumCost([6, 5, 7, 9, 2, 2]) == 23


def test_example3():
    assert Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1().minimumCost([5, 5]) == 10
