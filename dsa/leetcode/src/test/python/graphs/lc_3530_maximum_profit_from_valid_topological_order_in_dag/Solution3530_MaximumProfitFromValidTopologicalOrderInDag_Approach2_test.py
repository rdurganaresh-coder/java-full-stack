import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_3530_maximum_profit_from_valid_topological_order_in_dag/python'))

import pytest

from Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2 import Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2


def test_example1():
    assert Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2().maxProfit(2, [[0, 1]], [2, 3]) == 8


def test_example2():
    assert Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2().maxProfit(3, [[0, 1], [0, 2]], [1, 6, 3]) == 25
