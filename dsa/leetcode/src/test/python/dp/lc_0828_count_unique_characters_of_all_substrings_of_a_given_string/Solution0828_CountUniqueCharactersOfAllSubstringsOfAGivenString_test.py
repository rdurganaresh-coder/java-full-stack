import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0828_count_unique_characters_of_all_substrings_of_a_given_string/python'))

import pytest

from Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString import Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString


def test_example1():
    assert Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString().uniqueLetterString('ABC') == 10


def test_example2():
    assert Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString().uniqueLetterString('ABA') == 8


def test_example3():
    assert Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString().uniqueLetterString('LEETCODE') == 92
