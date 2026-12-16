import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2911_minimum_changes_to_make_k_semi_palindromes/python'))

import pytest

from Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1 import Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1


def test_example1():
    assert Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1().minimumChanges('abcac', 2) == 1


def test_example2():
    assert Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1().minimumChanges('abcdef', 2) == 2


def test_example3():
    assert Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1().minimumChanges('aabbaa', 3) == 0
