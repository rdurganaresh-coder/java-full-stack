import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2514_count_anagrams/python'))

import pytest

from Solution2514_CountAnagrams import Solution2514_CountAnagrams


def test_example1():
    assert Solution2514_CountAnagrams().countAnagrams('too hot') == 18


def test_example2():
    assert Solution2514_CountAnagrams().countAnagrams('aa') == 1
