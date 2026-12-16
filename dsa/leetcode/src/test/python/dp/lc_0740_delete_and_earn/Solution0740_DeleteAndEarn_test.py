import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0740_delete_and_earn/python'))

import pytest

from Solution0740_DeleteAndEarn import Solution0740_DeleteAndEarn


def test_example1():
    assert Solution0740_DeleteAndEarn().deleteAndEarn([3, 4, 2]) == 6


def test_example2():
    assert Solution0740_DeleteAndEarn().deleteAndEarn([2, 2, 3, 3, 3, 4]) == 9
