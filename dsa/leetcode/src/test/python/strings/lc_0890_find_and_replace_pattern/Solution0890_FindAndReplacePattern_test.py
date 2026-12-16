import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0890_find_and_replace_pattern/python'))

import pytest

from Solution0890_FindAndReplacePattern import Solution0890_FindAndReplacePattern


def test_example1():
    assert sorted(map(repr, Solution0890_FindAndReplacePattern().findAndReplacePattern(['abc', 'deq', 'mee', 'aqq', 'dkd', 'ccc'], 'abb'))) == sorted(map(repr, ['mee', 'aqq']))


def test_example2():
    assert sorted(map(repr, Solution0890_FindAndReplacePattern().findAndReplacePattern(['a', 'b', 'c'], 'a'))) == sorted(map(repr, ['a', 'b', 'c']))
