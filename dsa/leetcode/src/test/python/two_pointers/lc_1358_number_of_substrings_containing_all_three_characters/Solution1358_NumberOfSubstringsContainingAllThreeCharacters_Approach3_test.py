import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1358_number_of_substrings_containing_all_three_characters/python'))

import pytest

from Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3 import Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3


def test_example1():
    assert Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3().numberOfSubstrings('abcabc') == 10


def test_example2():
    assert Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3().numberOfSubstrings('aaacb') == 3


def test_example3():
    assert Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3().numberOfSubstrings('abc') == 1
