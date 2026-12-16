import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1048_longest_string_chain/python'))

import pytest

from Solution1048_LongestStringChain import Solution1048_LongestStringChain


def test_example1():
    assert Solution1048_LongestStringChain().longestStrChain(['a', 'b', 'ba', 'bca', 'bda', 'bdca']) == 4


def test_example2():
    assert Solution1048_LongestStringChain().longestStrChain(['xbc', 'pcxbcf', 'xb', 'cxbc', 'pcxbc']) == 5


def test_example3():
    assert Solution1048_LongestStringChain().longestStrChain(['abcd', 'dbqca']) == 1
