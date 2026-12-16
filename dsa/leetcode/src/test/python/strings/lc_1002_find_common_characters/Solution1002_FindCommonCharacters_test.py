import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1002_find_common_characters/python'))

import pytest

from Solution1002_FindCommonCharacters import Solution1002_FindCommonCharacters


def test_example1():
    assert sorted(map(repr, Solution1002_FindCommonCharacters().commonChars(['bella', 'label', 'roller']))) == sorted(map(repr, ['e', 'l', 'l']))


def test_example2():
    assert sorted(map(repr, Solution1002_FindCommonCharacters().commonChars(['cool', 'lock', 'cook']))) == sorted(map(repr, ['c', 'o']))
