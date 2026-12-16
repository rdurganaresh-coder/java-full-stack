import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3076_shortest_uncommon_substring_in_an_array/python'))

import pytest

from Solution3076_ShortestUncommonSubstringInAnArray import Solution3076_ShortestUncommonSubstringInAnArray


def test_example1():
    assert Solution3076_ShortestUncommonSubstringInAnArray().shortestSubstrings(['cab', 'ad', 'bad', 'c']) == ['ab', '', 'ba', '']


def test_example2():
    assert Solution3076_ShortestUncommonSubstringInAnArray().shortestSubstrings(['abc', 'bcd', 'abcd']) == ['', '', 'abcd']
