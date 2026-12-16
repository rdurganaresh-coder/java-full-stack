import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1653_minimum_deletions_to_make_string_balanced/python'))

import pytest

from Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2 import Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2


def test_example1():
    assert Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2().minimumDeletions('aababbab') == 2


def test_example2():
    assert Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2().minimumDeletions('bbaaaaabb') == 2
