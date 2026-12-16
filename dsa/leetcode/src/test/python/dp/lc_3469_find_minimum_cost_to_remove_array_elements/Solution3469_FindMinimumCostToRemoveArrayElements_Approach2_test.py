import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3469_find_minimum_cost_to_remove_array_elements/python'))

import pytest

from Solution3469_FindMinimumCostToRemoveArrayElements_Approach2 import Solution3469_FindMinimumCostToRemoveArrayElements_Approach2


def test_example1():
    assert Solution3469_FindMinimumCostToRemoveArrayElements_Approach2().minCost([6, 2, 8, 4]) == 12


def test_example2():
    assert Solution3469_FindMinimumCostToRemoveArrayElements_Approach2().minCost([2, 1, 3, 3]) == 5
