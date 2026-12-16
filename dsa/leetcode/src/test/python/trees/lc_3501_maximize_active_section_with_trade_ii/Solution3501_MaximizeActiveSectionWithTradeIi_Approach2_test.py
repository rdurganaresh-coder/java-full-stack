import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3501_maximize_active_section_with_trade_ii/python'))

import pytest

from Solution3501_MaximizeActiveSectionWithTradeIi_Approach2 import Solution3501_MaximizeActiveSectionWithTradeIi_Approach2


def test_example1():
    assert Solution3501_MaximizeActiveSectionWithTradeIi_Approach2().maxActiveSectionsAfterTrade('01', [[0, 1]]) == [1]


def test_example2():
    assert Solution3501_MaximizeActiveSectionWithTradeIi_Approach2().maxActiveSectionsAfterTrade('0100', [[0, 3], [0, 2], [1, 3], [2, 3]]) == [4, 3, 1, 1]


def test_example3():
    assert Solution3501_MaximizeActiveSectionWithTradeIi_Approach2().maxActiveSectionsAfterTrade('1000100', [[1, 5], [0, 6], [0, 4]]) == [6, 7, 2]


def test_example4():
    assert Solution3501_MaximizeActiveSectionWithTradeIi_Approach2().maxActiveSectionsAfterTrade('01010', [[0, 3], [1, 4], [1, 3]]) == [4, 4, 2]
