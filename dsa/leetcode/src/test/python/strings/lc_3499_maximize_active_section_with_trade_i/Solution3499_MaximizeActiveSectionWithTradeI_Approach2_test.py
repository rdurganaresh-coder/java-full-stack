import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3499_maximize_active_section_with_trade_i/python'))

import pytest

from Solution3499_MaximizeActiveSectionWithTradeI_Approach2 import Solution3499_MaximizeActiveSectionWithTradeI_Approach2


def test_example1():
    assert Solution3499_MaximizeActiveSectionWithTradeI_Approach2().maxActiveSectionsAfterTrade('01') == 1


def test_example2():
    assert Solution3499_MaximizeActiveSectionWithTradeI_Approach2().maxActiveSectionsAfterTrade('0100') == 4


def test_example3():
    assert Solution3499_MaximizeActiveSectionWithTradeI_Approach2().maxActiveSectionsAfterTrade('1000100') == 7


def test_example4():
    assert Solution3499_MaximizeActiveSectionWithTradeI_Approach2().maxActiveSectionsAfterTrade('01010') == 4
