import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0438_find_all_anagrams_in_a_string/python'))

import pytest

from Solution0438_FindAllAnagramsInAString import Solution0438_FindAllAnagramsInAString


def test_example1():
    assert sorted(map(repr, Solution0438_FindAllAnagramsInAString().findAnagrams('cbaebabacd', 'abc'))) == sorted(map(repr, [0, 6]))


def test_example2():
    assert sorted(map(repr, Solution0438_FindAllAnagramsInAString().findAnagrams('abab', 'ab'))) == sorted(map(repr, [0, 1, 2]))
