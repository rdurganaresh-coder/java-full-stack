import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2586_count_the_number_of_vowel_strings_in_range/python'))

import pytest

from Solution2586_CountTheNumberOfVowelStringsInRange_Approach1 import Solution2586_CountTheNumberOfVowelStringsInRange_Approach1


def test_example1():
    assert Solution2586_CountTheNumberOfVowelStringsInRange_Approach1().vowelStrings(['are', 'amy', 'u'], 0, 2) == 2


def test_example2():
    assert Solution2586_CountTheNumberOfVowelStringsInRange_Approach1().vowelStrings(['hey', 'aeo', 'mu', 'ooo', 'artro'], 1, 4) == 3
