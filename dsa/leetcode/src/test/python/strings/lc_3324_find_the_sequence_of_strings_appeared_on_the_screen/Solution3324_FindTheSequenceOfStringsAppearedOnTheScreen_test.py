import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3324_find_the_sequence_of_strings_appeared_on_the_screen/python'))

import pytest

from Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen import Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen


def test_example1():
    assert Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen().stringSequence('abc') == ['a', 'aa', 'ab', 'aba', 'abb', 'abc']


def test_example2():
    assert Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen().stringSequence('he') == ['a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'ha', 'hb', 'hc', 'hd', 'he']
