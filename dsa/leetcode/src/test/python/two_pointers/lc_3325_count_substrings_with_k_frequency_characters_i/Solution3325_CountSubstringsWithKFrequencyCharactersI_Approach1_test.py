import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3325_count_substrings_with_k_frequency_characters_i/python'))

import pytest

from Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1 import Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1


def test_example1():
    assert Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1().numberOfSubstrings('abacb', 2) == 4


def test_example2():
    assert Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1().numberOfSubstrings('abcde', 1) == 15
