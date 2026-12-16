import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2448_minimum_cost_to_make_array_equal/python'))

import pytest

from Solution2448_MinimumCostToMakeArrayEqual import Solution2448_MinimumCostToMakeArrayEqual


def test_example1():
    assert Solution2448_MinimumCostToMakeArrayEqual().minCost([1, 3, 5, 2], [2, 3, 1, 14]) == 8


def test_example2():
    assert Solution2448_MinimumCostToMakeArrayEqual().minCost([2, 2, 2, 2, 2], [4, 2, 8, 1, 3]) == 0
