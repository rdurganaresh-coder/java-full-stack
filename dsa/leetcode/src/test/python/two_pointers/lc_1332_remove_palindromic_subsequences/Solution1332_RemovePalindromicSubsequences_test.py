import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1332_remove_palindromic_subsequences/python'))

import pytest

from Solution1332_RemovePalindromicSubsequences import Solution1332_RemovePalindromicSubsequences


def test_example1():
    assert Solution1332_RemovePalindromicSubsequences().removePalindromeSub('ababa') == 1


def test_example2():
    assert Solution1332_RemovePalindromicSubsequences().removePalindromeSub('abb') == 2


def test_example3():
    assert Solution1332_RemovePalindromicSubsequences().removePalindromeSub('baabb') == 2
