import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1081_smallest_subsequence_of_distinct_characters/python'))

import pytest

from Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2 import Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2


def test_example1():
    assert Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2().smallestSubsequence('bcabc') == 'abc'


def test_example2():
    assert Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2().smallestSubsequence('cbacdcbc') == 'acdb'
