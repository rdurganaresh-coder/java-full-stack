import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0131_palindrome_partitioning/python'))

import pytest

from Solution0131_PalindromePartitioning import Solution0131_PalindromePartitioning


def test_example1():
    assert Solution0131_PalindromePartitioning().partition('aab') == [['a', 'a', 'b'], ['aa', 'b']]


def test_example2():
    assert Solution0131_PalindromePartitioning().partition('a') == [['a']]
