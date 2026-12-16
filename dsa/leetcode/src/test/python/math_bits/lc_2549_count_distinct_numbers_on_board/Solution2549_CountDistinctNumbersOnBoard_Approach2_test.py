import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2549_count_distinct_numbers_on_board/python'))

import pytest

from Solution2549_CountDistinctNumbersOnBoard_Approach2 import Solution2549_CountDistinctNumbersOnBoard_Approach2


def test_example1():
    assert Solution2549_CountDistinctNumbersOnBoard_Approach2().distinctIntegers(5) == 4


def test_example2():
    assert Solution2549_CountDistinctNumbersOnBoard_Approach2().distinctIntegers(3) == 2
