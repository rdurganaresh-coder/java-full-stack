import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0956_tallest_billboard/python'))

import pytest

from Solution0956_TallestBillboard_Approach2 import Solution0956_TallestBillboard_Approach2


def test_example1():
    assert Solution0956_TallestBillboard_Approach2().tallestBillboard([1, 2, 3, 6]) == 6


def test_example2():
    assert Solution0956_TallestBillboard_Approach2().tallestBillboard([1, 2, 3, 4, 5, 6]) == 10


def test_example3():
    assert Solution0956_TallestBillboard_Approach2().tallestBillboard([1, 2]) == 0
