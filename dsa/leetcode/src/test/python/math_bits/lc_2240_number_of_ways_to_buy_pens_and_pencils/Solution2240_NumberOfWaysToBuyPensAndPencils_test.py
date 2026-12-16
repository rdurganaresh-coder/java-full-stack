import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2240_number_of_ways_to_buy_pens_and_pencils/python'))

import pytest

from Solution2240_NumberOfWaysToBuyPensAndPencils import Solution2240_NumberOfWaysToBuyPensAndPencils


def test_example1():
    assert Solution2240_NumberOfWaysToBuyPensAndPencils().waysToBuyPensPencils(20, 10, 5) == 9


def test_example2():
    assert Solution2240_NumberOfWaysToBuyPensAndPencils().waysToBuyPensPencils(5, 10, 10) == 1
