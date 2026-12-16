import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1310_xor_queries_of_a_subarray/python'))

import pytest

from Solution1310_XorQueriesOfASubarray_Approach2 import Solution1310_XorQueriesOfASubarray_Approach2


def test_example1():
    assert Solution1310_XorQueriesOfASubarray_Approach2().xorQueries([1, 3, 4, 8], [[0, 1], [1, 2], [0, 3], [3, 3]]) == [2, 7, 14, 8]


def test_example2():
    assert Solution1310_XorQueriesOfASubarray_Approach2().xorQueries([4, 8, 2, 10], [[2, 3], [1, 3], [0, 0], [0, 3]]) == [8, 0, 4, 4]
