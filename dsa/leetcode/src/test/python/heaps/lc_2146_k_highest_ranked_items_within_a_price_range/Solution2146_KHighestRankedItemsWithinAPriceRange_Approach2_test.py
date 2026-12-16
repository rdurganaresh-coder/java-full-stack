import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2146_k_highest_ranked_items_within_a_price_range/python'))

import pytest

from Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2 import Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2


def test_example1():
    assert Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2().highestRankedKItems([[1, 2, 0, 1], [1, 3, 0, 1], [0, 2, 5, 1]], [2, 5], [0, 0], 3) == [[0, 1], [1, 1], [2, 1]]


def test_example2():
    assert Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2().highestRankedKItems([[1, 2, 0, 1], [1, 3, 3, 1], [0, 2, 5, 1]], [2, 3], [2, 3], 2) == [[2, 1], [1, 2]]


def test_example3():
    assert Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2().highestRankedKItems([[1, 1, 1], [0, 0, 1], [2, 3, 4]], [2, 3], [0, 0], 3) == [[2, 1], [2, 0]]
