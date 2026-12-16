import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3306_count_of_substrings_containing_every_vowel_and_k_consonants_ii/python'))

import pytest

from Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3 import Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3


def test_example1():
    assert Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3().countOfSubstrings('aeioqq', 1) == 0


def test_example2():
    assert Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3().countOfSubstrings('aeiou', 0) == 1


def test_example3():
    assert Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3().countOfSubstrings('ieaouqqieaouqq', 1) == 3
