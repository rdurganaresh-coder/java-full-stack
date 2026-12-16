import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0857_minimum_cost_to_hire_k_workers/python'))

import pytest

from Solution0857_MinimumCostToHireKWorkers import Solution0857_MinimumCostToHireKWorkers


def test_example1():
    assert Solution0857_MinimumCostToHireKWorkers().mincostToHireWorkers([10, 20, 5], [70, 50, 30], 2) == pytest.approx(105.0, abs=1e-5)


def test_example2():
    assert Solution0857_MinimumCostToHireKWorkers().mincostToHireWorkers([3, 1, 10, 10, 1], [4, 8, 2, 2, 7], 3) == pytest.approx(30.66667, abs=1e-5)
