import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2193_minimum_number_of_moves_to_make_palindrome/python'))

import pytest

from Solution2193_MinimumNumberOfMovesToMakePalindrome import Solution2193_MinimumNumberOfMovesToMakePalindrome


def test_example1():
    assert Solution2193_MinimumNumberOfMovesToMakePalindrome().minMovesToMakePalindrome('aabb') == 2


def test_example2():
    assert Solution2193_MinimumNumberOfMovesToMakePalindrome().minMovesToMakePalindrome('letelt') == 2
