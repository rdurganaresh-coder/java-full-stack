import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1593_split_a_string_into_the_max_number_of_unique_substrings/python'))

import pytest

from Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2 import Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2


def test_example1():
    assert Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2().maxUniqueSplit('ababccc') == 5


def test_example2():
    assert Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2().maxUniqueSplit('aba') == 2


def test_example3():
    assert Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2().maxUniqueSplit('aa') == 1
