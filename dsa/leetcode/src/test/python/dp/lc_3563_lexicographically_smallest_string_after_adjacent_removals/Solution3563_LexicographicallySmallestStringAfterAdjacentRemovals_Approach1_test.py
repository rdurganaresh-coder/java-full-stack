import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3563_lexicographically_smallest_string_after_adjacent_removals/python'))

import pytest

from Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1 import Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1


def test_example1():
    assert Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1().lexicographicallySmallestString('abc') == 'a'


def test_example2():
    assert Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1().lexicographicallySmallestString('bcda') == ''


def test_example3():
    assert Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1().lexicographicallySmallestString('zdce') == 'zdce'
