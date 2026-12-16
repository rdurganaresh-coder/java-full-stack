import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2216_minimum_deletions_to_make_array_beautiful/python'))

import pytest

from Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1 import Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1


def test_example1():
    assert Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1().minDeletion([1, 1, 2, 3, 5]) == 1


def test_example2():
    assert Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1().minDeletion([1, 1, 2, 2, 3, 3]) == 2
