import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1750_minimum_length_of_string_after_deleting_similar_ends/python'))

import pytest

from Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2 import Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2


def test_example1():
    assert Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2().minimumLength('ca') == 2


def test_example2():
    assert Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2().minimumLength('cabaabac') == 0


def test_example3():
    assert Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2().minimumLength('aabccabba') == 3
