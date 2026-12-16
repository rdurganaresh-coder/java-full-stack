import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0652_find_duplicate_subtrees/python'))

import pytest

from Solution0652_FindDuplicateSubtrees import Solution0652_FindDuplicateSubtrees


def test_example1():
    assert Solution0652_FindDuplicateSubtrees().findDuplicateSubtrees([1, 2, 3, 4, None, 2, 4, None, None, 4]) == [[2, 4], [4]]


def test_example2():
    assert Solution0652_FindDuplicateSubtrees().findDuplicateSubtrees([2, 1, 1]) == [[1]]


def test_example3():
    assert Solution0652_FindDuplicateSubtrees().findDuplicateSubtrees([2, 2, 2, 3, None, 3, None]) == [[2, 3], [3]]
