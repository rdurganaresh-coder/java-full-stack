import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1768_merge_strings_alternately/python'))

import pytest

from Solution1768_MergeStringsAlternately_Approach1 import Solution1768_MergeStringsAlternately_Approach1


def test_example1():
    assert Solution1768_MergeStringsAlternately_Approach1().mergeAlternately('abc', 'pqr') == 'apbqcr'


def test_example2():
    assert Solution1768_MergeStringsAlternately_Approach1().mergeAlternately('ab', 'pqrs') == 'apbqrs'


def test_example3():
    assert Solution1768_MergeStringsAlternately_Approach1().mergeAlternately('abcd', 'pq') == 'apbqcd'
