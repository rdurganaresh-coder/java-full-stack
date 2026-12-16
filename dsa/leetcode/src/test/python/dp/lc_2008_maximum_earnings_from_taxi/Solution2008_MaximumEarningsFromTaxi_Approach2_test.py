import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2008_maximum_earnings_from_taxi/python'))

import pytest

from Solution2008_MaximumEarningsFromTaxi_Approach2 import Solution2008_MaximumEarningsFromTaxi_Approach2


def test_example1():
    assert Solution2008_MaximumEarningsFromTaxi_Approach2().maxTaxiEarnings(5, [[2, 5, 4], [1, 5, 1]]) == 7


def test_example2():
    assert Solution2008_MaximumEarningsFromTaxi_Approach2().maxTaxiEarnings(20, [[1, 6, 1], [3, 10, 2], [10, 12, 3], [11, 12, 2], [12, 15, 2], [13, 18, 1]]) == 20
