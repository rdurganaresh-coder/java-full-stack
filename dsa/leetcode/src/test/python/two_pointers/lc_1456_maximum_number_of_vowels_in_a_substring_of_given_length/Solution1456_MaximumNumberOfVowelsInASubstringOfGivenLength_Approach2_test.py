import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1456_maximum_number_of_vowels_in_a_substring_of_given_length/python'))

import pytest

from Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2 import Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2


def test_example1():
    assert Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2().maxVowels('abciiidef', 3) == 3


def test_example2():
    assert Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2().maxVowels('aeiou', 2) == 2


def test_example3():
    assert Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2().maxVowels('leetcode', 3) == 2
