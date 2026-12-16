import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0441_arranging_coins/python'))

import pytest

from Solution0441_ArrangingCoins import Solution0441_ArrangingCoins


def test_example1():
    assert Solution0441_ArrangingCoins().arrangeCoins(5) == 2


def test_example2():
    assert Solution0441_ArrangingCoins().arrangeCoins(8) == 3
