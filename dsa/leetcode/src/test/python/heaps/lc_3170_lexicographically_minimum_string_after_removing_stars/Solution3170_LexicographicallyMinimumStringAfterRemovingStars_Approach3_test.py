import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3170_lexicographically_minimum_string_after_removing_stars/python'))

import pytest

from Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3 import Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3


def test_example1():
    assert Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3().clearStars('aaba*') == 'aab'


def test_example2():
    assert Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3().clearStars('abc') == 'abc'
