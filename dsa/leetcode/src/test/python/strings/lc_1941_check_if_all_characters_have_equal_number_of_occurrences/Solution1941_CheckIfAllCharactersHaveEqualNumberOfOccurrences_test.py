import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1941_check_if_all_characters_have_equal_number_of_occurrences/python'))

import pytest

from Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences import Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences


def test_example1():
    assert Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences().areOccurrencesEqual('abacbc') == True


def test_example2():
    assert Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences().areOccurrencesEqual('aaabb') == False
