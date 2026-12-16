import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0522_longest_uncommon_subsequence_ii/python'))

import pytest

from Solution0522_LongestUncommonSubsequenceIi import Solution0522_LongestUncommonSubsequenceIi


def test_example1():
    assert Solution0522_LongestUncommonSubsequenceIi().findLUSlength(['aba', 'cdc', 'eae']) == 3


def test_example2():
    assert Solution0522_LongestUncommonSubsequenceIi().findLUSlength(['aaa', 'aaa', 'aa']) == -1
