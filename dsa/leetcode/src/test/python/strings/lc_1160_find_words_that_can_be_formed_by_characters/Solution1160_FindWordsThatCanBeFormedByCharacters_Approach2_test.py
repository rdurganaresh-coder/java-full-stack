import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1160_find_words_that_can_be_formed_by_characters/python'))

import pytest

from Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2 import Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2


def test_example1():
    assert Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2().countCharacters(['cat', 'bt', 'hat', 'tree'], 'atach') == 6


def test_example2():
    assert Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2().countCharacters(['hello', 'world', 'leetcode'], 'welldonehoneyr') == 10
