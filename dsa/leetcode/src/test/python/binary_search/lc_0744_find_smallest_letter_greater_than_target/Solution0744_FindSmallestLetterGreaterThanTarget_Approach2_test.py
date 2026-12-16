import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0744_find_smallest_letter_greater_than_target/python'))

import pytest

from Solution0744_FindSmallestLetterGreaterThanTarget_Approach2 import Solution0744_FindSmallestLetterGreaterThanTarget_Approach2


def test_example1():
    assert Solution0744_FindSmallestLetterGreaterThanTarget_Approach2().nextGreatestLetter(['c', 'f', 'j'], 'a') == 'c'


def test_example2():
    assert Solution0744_FindSmallestLetterGreaterThanTarget_Approach2().nextGreatestLetter(['c', 'f', 'j'], 'c') == 'f'


def test_example3():
    assert Solution0744_FindSmallestLetterGreaterThanTarget_Approach2().nextGreatestLetter(['x', 'x', 'y', 'y'], 'z') == 'x'
