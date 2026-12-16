import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1897_redistribute_characters_to_make_all_strings_equal/python'))

import pytest

from Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2 import Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2


def test_example1():
    assert Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2().makeEqual(['abc', 'aabc', 'bc']) == True


def test_example2():
    assert Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2().makeEqual(['ab', 'a']) == False
