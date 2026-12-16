import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2438_range_product_queries_of_powers/python'))

import pytest

from Solution2438_RangeProductQueriesOfPowers_Approach2 import Solution2438_RangeProductQueriesOfPowers_Approach2


def test_example1():
    assert Solution2438_RangeProductQueriesOfPowers_Approach2().productQueries(15, [[0, 1], [2, 2], [0, 3]]) == [2, 4, 64]


def test_example2():
    assert Solution2438_RangeProductQueriesOfPowers_Approach2().productQueries(2, [[0, 0]]) == [2]
