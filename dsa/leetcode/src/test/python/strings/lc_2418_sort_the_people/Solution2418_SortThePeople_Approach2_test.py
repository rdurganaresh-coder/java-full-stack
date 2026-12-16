import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2418_sort_the_people/python'))

import pytest

from Solution2418_SortThePeople_Approach2 import Solution2418_SortThePeople_Approach2


def test_example1():
    assert Solution2418_SortThePeople_Approach2().sortPeople(['Mary', 'John', 'Emma'], [180, 165, 170]) == ['Mary', 'Emma', 'John']


def test_example2():
    assert Solution2418_SortThePeople_Approach2().sortPeople(['Alice', 'Bob', 'Bob'], [155, 185, 150]) == ['Bob', 'Alice', 'Bob']
