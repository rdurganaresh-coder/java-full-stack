import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3452_sum_of_good_numbers/python'))

import pytest

from Solution3452_SumOfGoodNumbers_Approach2 import Solution3452_SumOfGoodNumbers_Approach2


def test_example1():
    assert Solution3452_SumOfGoodNumbers_Approach2().sumOfGoodNumbers([1, 3, 2, 1, 5, 4], 2) == 12


def test_example2():
    assert Solution3452_SumOfGoodNumbers_Approach2().sumOfGoodNumbers([2, 1], 1) == 2
