import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0132_palindrome_partitioning_ii/python'))

import pytest

from Solution0132_PalindromePartitioningIi import Solution0132_PalindromePartitioningIi


def test_example1():
    assert Solution0132_PalindromePartitioningIi().minCut('aab') == 1


def test_example2():
    assert Solution0132_PalindromePartitioningIi().minCut('a') == 0


def test_example3():
    assert Solution0132_PalindromePartitioningIi().minCut('ab') == 1
