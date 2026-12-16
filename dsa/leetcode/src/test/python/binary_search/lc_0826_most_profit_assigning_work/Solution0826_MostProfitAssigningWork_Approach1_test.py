import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0826_most_profit_assigning_work/python'))

import pytest

from Solution0826_MostProfitAssigningWork_Approach1 import Solution0826_MostProfitAssigningWork_Approach1


def test_example1():
    assert Solution0826_MostProfitAssigningWork_Approach1().maxProfitAssignment([2, 4, 6, 8, 10], [10, 20, 30, 40, 50], [4, 5, 6, 7]) == 100


def test_example2():
    assert Solution0826_MostProfitAssigningWork_Approach1().maxProfitAssignment([85, 47, 57], [24, 66, 99], [40, 25, 25]) == 0
