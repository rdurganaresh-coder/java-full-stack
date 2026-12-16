import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3327_check_if_dfs_strings_are_palindromes/python'))

import pytest

from Solution3327_CheckIfDfsStringsArePalindromes import Solution3327_CheckIfDfsStringsArePalindromes


def test_example1():
    assert Solution3327_CheckIfDfsStringsArePalindromes().findAnswer([-1, 0, 0, 1, 1, 2], 'aababa') == [True, True, False, True, True, True]


def test_example2():
    assert Solution3327_CheckIfDfsStringsArePalindromes().findAnswer([-1, 0, 0, 0, 0], 'aabcb') == [True, True, True, True, True]
