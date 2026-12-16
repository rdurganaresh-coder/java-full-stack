import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3545_minimum_deletions_for_at_most_k_distinct_characters/python'))

import pytest

from Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2 import Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2


def test_example1():
    assert Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2().minDeletion('abc', 2) == 1


def test_example2():
    assert Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2().minDeletion('aabb', 2) == 0


def test_example3():
    assert Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2().minDeletion('yyyzz', 1) == 2
