import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1957_delete_characters_to_make_fancy_string/python'))

import pytest

from Solution1957_DeleteCharactersToMakeFancyString_Approach1 import Solution1957_DeleteCharactersToMakeFancyString_Approach1


def test_example1():
    assert Solution1957_DeleteCharactersToMakeFancyString_Approach1().makeFancyString('leeetcode') == 'leetcode'


def test_example2():
    assert Solution1957_DeleteCharactersToMakeFancyString_Approach1().makeFancyString('aaabaaaa') == 'aabaa'


def test_example3():
    assert Solution1957_DeleteCharactersToMakeFancyString_Approach1().makeFancyString('aab') == 'aab'
