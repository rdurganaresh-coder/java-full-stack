import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2706_buy_two_chocolates/python'))

import pytest

from Solution2706_BuyTwoChocolates_Approach2 import Solution2706_BuyTwoChocolates_Approach2


def test_example1():
    assert Solution2706_BuyTwoChocolates_Approach2().buyChoco([1, 2, 2], 3) == 0


def test_example2():
    assert Solution2706_BuyTwoChocolates_Approach2().buyChoco([3, 2, 3], 3) == 3
