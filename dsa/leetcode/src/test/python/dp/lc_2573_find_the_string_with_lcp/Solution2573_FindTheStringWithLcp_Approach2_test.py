import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2573_find_the_string_with_lcp/python'))

import pytest

from Solution2573_FindTheStringWithLcp_Approach2 import Solution2573_FindTheStringWithLcp_Approach2


def test_example1():
    assert Solution2573_FindTheStringWithLcp_Approach2().findTheString([[4, 0, 2, 0], [0, 3, 0, 1], [2, 0, 2, 0], [0, 1, 0, 1]]) == 'abab'


def test_example2():
    assert Solution2573_FindTheStringWithLcp_Approach2().findTheString([[4, 3, 2, 1], [3, 3, 2, 1], [2, 2, 2, 1], [1, 1, 1, 1]]) == 'aaaa'


def test_example3():
    assert Solution2573_FindTheStringWithLcp_Approach2().findTheString([[4, 3, 2, 1], [3, 3, 2, 1], [2, 2, 2, 1], [1, 1, 1, 3]]) == ''
