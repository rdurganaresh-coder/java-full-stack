import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2564_substring_xor_queries/python'))

import pytest

from Solution2564_SubstringXorQueries_Approach1 import Solution2564_SubstringXorQueries_Approach1


def test_example1():
    assert Solution2564_SubstringXorQueries_Approach1().substringXorQueries('101101', [[0, 5], [1, 2]]) == [[0, 2], [2, 3]]


def test_example2():
    assert Solution2564_SubstringXorQueries_Approach1().substringXorQueries('0101', [[12, 8]]) == [[-1, -1]]


def test_example3():
    assert Solution2564_SubstringXorQueries_Approach1().substringXorQueries('1', [[4, 5]]) == [[0, 0]]
