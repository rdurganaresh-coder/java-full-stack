import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0049_group_anagrams/python'))

import pytest

from Solution0049_GroupAnagrams_Approach1 import Solution0049_GroupAnagrams_Approach1


def test_example1():
    assert sorted(map(repr, Solution0049_GroupAnagrams_Approach1().groupAnagrams(['eat', 'tea', 'tan', 'ate', 'nat', 'bat']))) == sorted(map(repr, [['bat'], ['nat', 'tan'], ['ate', 'eat', 'tea']]))


def test_example2():
    assert sorted(map(repr, Solution0049_GroupAnagrams_Approach1().groupAnagrams(['']))) == sorted(map(repr, [['']]))


def test_example3():
    assert sorted(map(repr, Solution0049_GroupAnagrams_Approach1().groupAnagrams(['a']))) == sorted(map(repr, [['a']]))
