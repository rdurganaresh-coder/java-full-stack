import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1801_number_of_orders_in_the_backlog/python'))

import pytest

from Solution1801_NumberOfOrdersInTheBacklog_Approach1 import Solution1801_NumberOfOrdersInTheBacklog_Approach1


def test_example1():
    assert Solution1801_NumberOfOrdersInTheBacklog_Approach1().getNumberOfBacklogOrders([[10, 5, 0], [15, 2, 1], [25, 1, 1], [30, 4, 0]]) == 6


def test_example2():
    assert Solution1801_NumberOfOrdersInTheBacklog_Approach1().getNumberOfBacklogOrders([[7, 1000000000, 1], [15, 3, 0], [5, 999999995, 0], [5, 1, 1]]) == 999999984
