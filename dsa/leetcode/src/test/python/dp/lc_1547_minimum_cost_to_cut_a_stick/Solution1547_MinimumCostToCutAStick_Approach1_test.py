import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1547_minimum_cost_to_cut_a_stick/python'))

import pytest

from Solution1547_MinimumCostToCutAStick_Approach1 import Solution1547_MinimumCostToCutAStick_Approach1


def test_example1():
    assert Solution1547_MinimumCostToCutAStick_Approach1().minCost(7, [1, 3, 4, 5]) == 16


def test_example2():
    assert Solution1547_MinimumCostToCutAStick_Approach1().minCost(9, [5, 6, 1, 4, 2]) == 22
