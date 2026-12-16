import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2942_find_words_containing_character/python'))

import pytest

from Solution2942_FindWordsContainingCharacter_Approach1 import Solution2942_FindWordsContainingCharacter_Approach1


def test_example1():
    assert sorted(map(repr, Solution2942_FindWordsContainingCharacter_Approach1().findWordsContaining(['leet', 'code'], 'e'))) == sorted(map(repr, [0, 1]))


def test_example2():
    assert sorted(map(repr, Solution2942_FindWordsContainingCharacter_Approach1().findWordsContaining(['abc', 'bcd', 'aaaa', 'cbc'], 'a'))) == sorted(map(repr, [0, 2]))


def test_example3():
    assert sorted(map(repr, Solution2942_FindWordsContainingCharacter_Approach1().findWordsContaining(['abc', 'bcd', 'aaaa', 'cbc'], 'z'))) == sorted(map(repr, []))
