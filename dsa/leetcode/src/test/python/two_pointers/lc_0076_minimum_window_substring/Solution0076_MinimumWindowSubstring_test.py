import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0076_minimum_window_substring/python'))

import pytest

from Solution0076_MinimumWindowSubstring import Solution0076_MinimumWindowSubstring


def test_example1():
    assert Solution0076_MinimumWindowSubstring().minWindow('ADOBECODEBANC', 'ABC') == 'BANC'


def test_example2():
    assert Solution0076_MinimumWindowSubstring().minWindow('a', 'a') == 'a'


def test_example3():
    assert Solution0076_MinimumWindowSubstring().minWindow('a', 'aa') == ''
