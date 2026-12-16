import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2825_make_string_a_subsequence_using_cyclic_increments/python'))

import pytest

from Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1 import Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1


def test_example1():
    assert Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1().canMakeSubsequence('abc', 'ad') == True


def test_example2():
    assert Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1().canMakeSubsequence('zc', 'ad') == True


def test_example3():
    assert Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach1().canMakeSubsequence('ab', 'd') == False
