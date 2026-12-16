import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2305_fair_distribution_of_cookies/python'))

import pytest

from Solution2305_FairDistributionOfCookies import Solution2305_FairDistributionOfCookies


def test_example1():
    assert Solution2305_FairDistributionOfCookies().distributeCookies([8, 15, 10, 20, 8], 2) == 31


def test_example2():
    assert Solution2305_FairDistributionOfCookies().distributeCookies([6, 1, 3, 2, 2, 4, 1, 2], 3) == 7
