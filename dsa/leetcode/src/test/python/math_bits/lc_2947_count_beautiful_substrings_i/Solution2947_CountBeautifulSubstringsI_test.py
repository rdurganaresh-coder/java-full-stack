import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2947_count_beautiful_substrings_i/python'))

import pytest

from Solution2947_CountBeautifulSubstringsI import Solution2947_CountBeautifulSubstringsI


def test_example1():
    assert Solution2947_CountBeautifulSubstringsI().beautifulSubstrings('baeyh', 2) == 2


def test_example2():
    assert Solution2947_CountBeautifulSubstringsI().beautifulSubstrings('abba', 1) == 3


def test_example3():
    assert Solution2947_CountBeautifulSubstringsI().beautifulSubstrings('bcdf', 1) == 0
