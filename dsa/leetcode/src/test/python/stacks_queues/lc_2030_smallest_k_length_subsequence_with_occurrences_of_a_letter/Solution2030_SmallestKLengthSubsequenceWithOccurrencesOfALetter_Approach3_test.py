import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2030_smallest_k_length_subsequence_with_occurrences_of_a_letter/python'))

import pytest

from Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3 import Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3


def test_example1():
    assert Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3().smallestSubsequence('leet', 3, 'e', 1) == 'eet'


def test_example2():
    assert Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3().smallestSubsequence('leetcode', 4, 'e', 2) == 'ecde'


def test_example3():
    assert Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3().smallestSubsequence('bb', 2, 'b', 2) == 'bb'
