import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1896_minimum_cost_to_change_the_final_value_of_expression/python'))

import pytest

from Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2 import Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2


def test_example1():
    assert Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2().minOperationsToFlip('1&(0|1)') == 1


def test_example2():
    assert Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2().minOperationsToFlip('(0&0)&(0&0&0)') == 3


def test_example3():
    assert Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2().minOperationsToFlip('(0|(1|0&1))') == 1
