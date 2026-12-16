import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0212_word_search_ii/python'))

import pytest

from Solution0212_WordSearchIi_Approach1 import Solution0212_WordSearchIi_Approach1


def test_example1():
    assert Solution0212_WordSearchIi_Approach1().findWords([['o', 'a', 'a', 'n'], ['e', 't', 'a', 'e'], ['i', 'h', 'k', 'r'], ['i', 'f', 'l', 'v']], ['oath', 'pea', 'eat', 'rain']) == ['eat', 'oath']


def test_example2():
    assert Solution0212_WordSearchIi_Approach1().findWords([['a', 'b'], ['c', 'd']], ['abcb']) == []
