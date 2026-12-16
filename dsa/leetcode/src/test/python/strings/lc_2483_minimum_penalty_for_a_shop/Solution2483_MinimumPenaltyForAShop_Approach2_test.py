import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2483_minimum_penalty_for_a_shop/python'))

import pytest

from Solution2483_MinimumPenaltyForAShop_Approach2 import Solution2483_MinimumPenaltyForAShop_Approach2


def test_example1():
    assert Solution2483_MinimumPenaltyForAShop_Approach2().bestClosingTime('YYNY') == 2


def test_example2():
    assert Solution2483_MinimumPenaltyForAShop_Approach2().bestClosingTime('NNNNN') == 0


def test_example3():
    assert Solution2483_MinimumPenaltyForAShop_Approach2().bestClosingTime('YYYY') == 4
