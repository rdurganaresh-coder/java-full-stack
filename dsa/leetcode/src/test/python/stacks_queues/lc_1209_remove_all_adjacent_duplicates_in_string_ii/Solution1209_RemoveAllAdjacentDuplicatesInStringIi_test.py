import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1209_remove_all_adjacent_duplicates_in_string_ii/python'))

import pytest

from Solution1209_RemoveAllAdjacentDuplicatesInStringIi import Solution1209_RemoveAllAdjacentDuplicatesInStringIi


def test_example1():
    assert Solution1209_RemoveAllAdjacentDuplicatesInStringIi().removeDuplicates('abcd', 2) == 'abcd'


def test_example2():
    assert Solution1209_RemoveAllAdjacentDuplicatesInStringIi().removeDuplicates('deeedbbcccbdaa', 3) == 'aa'


def test_example3():
    assert Solution1209_RemoveAllAdjacentDuplicatesInStringIi().removeDuplicates('pbbcggttciiippooaais', 2) == 'ps'
