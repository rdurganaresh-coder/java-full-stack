import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2462_total_cost_to_hire_k_workers/python'))

import pytest

from Solution2462_TotalCostToHireKWorkers_Approach2 import Solution2462_TotalCostToHireKWorkers_Approach2


def test_example1():
    assert Solution2462_TotalCostToHireKWorkers_Approach2().totalCost([17, 12, 10, 2, 7, 2, 11, 20, 8], 3, 4) == 11


def test_example2():
    assert Solution2462_TotalCostToHireKWorkers_Approach2().totalCost([1, 2, 4, 1], 3, 3) == 4
