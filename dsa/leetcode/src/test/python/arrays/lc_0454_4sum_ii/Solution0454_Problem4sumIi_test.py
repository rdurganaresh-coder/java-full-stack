import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0454_4sum_ii/python'))

import pytest

from Solution0454_Problem4sumIi import Solution0454_Problem4sumIi


def test_example1():
    assert Solution0454_Problem4sumIi().fourSumCount([1, 2], [-2, -1], [-1, 2], [0, 2]) == 2


def test_example2():
    assert Solution0454_Problem4sumIi().fourSumCount([0], [0], [0], [0]) == 1
