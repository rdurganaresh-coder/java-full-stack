import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0916_word_subsets/python'))

import pytest

from Solution0916_WordSubsets_Approach2 import Solution0916_WordSubsets_Approach2


def test_example1():
    assert sorted(map(repr, Solution0916_WordSubsets_Approach2().wordSubsets(['amazon', 'apple', 'facebook', 'google', 'leetcode'], ['e', 'o']))) == sorted(map(repr, ['facebook', 'google', 'leetcode']))


def test_example2():
    assert sorted(map(repr, Solution0916_WordSubsets_Approach2().wordSubsets(['amazon', 'apple', 'facebook', 'google', 'leetcode'], ['lc', 'eo']))) == sorted(map(repr, ['leetcode']))


def test_example3():
    assert sorted(map(repr, Solution0916_WordSubsets_Approach2().wordSubsets(['acaac', 'cccbb', 'aacbb', 'caacc', 'bcbbb'], ['c', 'cc', 'b']))) == sorted(map(repr, ['cccbb']))
