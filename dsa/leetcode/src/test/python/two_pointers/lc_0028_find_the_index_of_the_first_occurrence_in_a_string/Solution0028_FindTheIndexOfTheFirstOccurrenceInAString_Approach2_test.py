import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0028_find_the_index_of_the_first_occurrence_in_a_string/python'))

import pytest

from Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2 import Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2


def test_example1():
    assert Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2().strStr('sadbutsad', 'sad') == 0


def test_example2():
    assert Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach2().strStr('leetcode', 'leeto') == -1
