import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1061_lexicographically_smallest_equivalent_string/python'))

import pytest

from Solution1061_LexicographicallySmallestEquivalentString_Approach2 import Solution1061_LexicographicallySmallestEquivalentString_Approach2


def test_example1():
    assert Solution1061_LexicographicallySmallestEquivalentString_Approach2().smallestEquivalentString('parker', 'morris', 'parser') == 'makkek'


def test_example2():
    assert Solution1061_LexicographicallySmallestEquivalentString_Approach2().smallestEquivalentString('hello', 'world', 'hold') == 'hdld'


def test_example3():
    assert Solution1061_LexicographicallySmallestEquivalentString_Approach2().smallestEquivalentString('leetcode', 'programs', 'sourcecode') == 'aauaaaaada'
