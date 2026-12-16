import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1910_remove_all_occurrences_of_a_substring/python'))

import pytest

from Solution1910_RemoveAllOccurrencesOfASubstring_Approach3 import Solution1910_RemoveAllOccurrencesOfASubstring_Approach3


def test_example1():
    assert Solution1910_RemoveAllOccurrencesOfASubstring_Approach3().removeOccurrences('daabcbaabcbc', 'abc') == 'dab'


def test_example2():
    assert Solution1910_RemoveAllOccurrencesOfASubstring_Approach3().removeOccurrences('axxxxyyyyb', 'xy') == 'ab'
