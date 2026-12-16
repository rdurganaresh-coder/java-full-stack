import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2100_find_good_days_to_rob_the_bank/python'))

import pytest

from Solution2100_FindGoodDaysToRobTheBank_Approach2 import Solution2100_FindGoodDaysToRobTheBank_Approach2


def test_example1():
    assert Solution2100_FindGoodDaysToRobTheBank_Approach2().goodDaysToRobBank([5, 3, 3, 3, 5, 6, 2], 2) == [2, 3]


def test_example2():
    assert Solution2100_FindGoodDaysToRobTheBank_Approach2().goodDaysToRobBank([1, 1, 1, 1, 1], 0) == [0, 1, 2, 3, 4]


def test_example3():
    assert Solution2100_FindGoodDaysToRobTheBank_Approach2().goodDaysToRobBank([1, 2, 3, 4, 5, 6], 2) == []
