import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2452_words_within_two_edits_of_dictionary/python'))

import pytest

from Solution2452_WordsWithinTwoEditsOfDictionary_Approach3 import Solution2452_WordsWithinTwoEditsOfDictionary_Approach3


def test_example1():
    assert Solution2452_WordsWithinTwoEditsOfDictionary_Approach3().twoEditWords(['word', 'note', 'ants', 'wood'], ['wood', 'joke', 'moat']) == ['word', 'note', 'wood']


def test_example2():
    assert Solution2452_WordsWithinTwoEditsOfDictionary_Approach3().twoEditWords(['yes'], ['not']) == []
