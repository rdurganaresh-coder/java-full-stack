import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1388_pizza_with_3n_slices/python'))

import pytest

from Solution1388_PizzaWith3nSlices_Approach2 import Solution1388_PizzaWith3nSlices_Approach2


def test_example1():
    assert Solution1388_PizzaWith3nSlices_Approach2().maxSizeSlices([1, 2, 3, 4, 5, 6]) == 10


def test_example2():
    assert Solution1388_PizzaWith3nSlices_Approach2().maxSizeSlices([8, 9, 8, 6, 1, 1]) == 16
