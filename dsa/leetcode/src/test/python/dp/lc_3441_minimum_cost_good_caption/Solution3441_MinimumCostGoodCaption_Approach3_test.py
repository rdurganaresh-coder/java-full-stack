import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3441_minimum_cost_good_caption/python'))

import pytest

from Solution3441_MinimumCostGoodCaption_Approach3 import Solution3441_MinimumCostGoodCaption_Approach3


def test_example1():
    assert Solution3441_MinimumCostGoodCaption_Approach3().minCostGoodCaption('cdcd') == 'cccc'


def test_example2():
    assert Solution3441_MinimumCostGoodCaption_Approach3().minCostGoodCaption('aca') == 'aaa'


def test_example3():
    assert Solution3441_MinimumCostGoodCaption_Approach3().minCostGoodCaption('bc') == ''
