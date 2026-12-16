import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3424_minimum_cost_to_make_arrays_identical/python'))

import pytest

from Solution3424_MinimumCostToMakeArraysIdentical_Approach2 import Solution3424_MinimumCostToMakeArraysIdentical_Approach2


def test_example1():
    assert Solution3424_MinimumCostToMakeArraysIdentical_Approach2().minCost([-7, 9, 5], [7, -2, -5], 2) == 13


def test_example2():
    assert Solution3424_MinimumCostToMakeArraysIdentical_Approach2().minCost([2, 1], [2, 1], 0) == 0
