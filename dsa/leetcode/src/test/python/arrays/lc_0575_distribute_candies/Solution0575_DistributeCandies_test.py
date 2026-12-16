import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0575_distribute_candies/python'))

import pytest

from Solution0575_DistributeCandies import Solution0575_DistributeCandies


def test_example1():
    assert Solution0575_DistributeCandies().distributeCandies([1, 1, 2, 2, 3, 3]) == 3


def test_example2():
    assert Solution0575_DistributeCandies().distributeCandies([1, 1, 2, 3]) == 2


def test_example3():
    assert Solution0575_DistributeCandies().distributeCandies([6, 6, 6, 6]) == 1
