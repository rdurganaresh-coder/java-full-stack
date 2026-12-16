import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2735_collecting_chocolates/python'))

import pytest

from Solution2735_CollectingChocolates import Solution2735_CollectingChocolates


def test_example1():
    assert Solution2735_CollectingChocolates().minCost([20, 1, 15], 5) == 13


def test_example2():
    assert Solution2735_CollectingChocolates().minCost([1, 2, 3], 4) == 6
