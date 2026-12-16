import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0030_substring_with_concatenation_of_all_words/python'))

import pytest

from Solution0030_SubstringWithConcatenationOfAllWords import Solution0030_SubstringWithConcatenationOfAllWords


def test_example1():
    assert sorted(map(repr, Solution0030_SubstringWithConcatenationOfAllWords().findSubstring('barfoothefoobarman', ['foo', 'bar']))) == sorted(map(repr, [0, 9]))


def test_example2():
    assert sorted(map(repr, Solution0030_SubstringWithConcatenationOfAllWords().findSubstring('wordgoodgoodgoodbestword', ['word', 'good', 'best', 'word']))) == sorted(map(repr, []))


def test_example3():
    assert sorted(map(repr, Solution0030_SubstringWithConcatenationOfAllWords().findSubstring('barfoofoobarthefoobarman', ['bar', 'foo', 'the']))) == sorted(map(repr, [6, 9, 12]))
