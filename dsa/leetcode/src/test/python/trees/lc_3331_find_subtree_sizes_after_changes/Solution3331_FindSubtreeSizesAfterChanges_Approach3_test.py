import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3331_find_subtree_sizes_after_changes/python'))

import pytest

from Solution3331_FindSubtreeSizesAfterChanges_Approach3 import Solution3331_FindSubtreeSizesAfterChanges_Approach3


def test_example1():
    assert Solution3331_FindSubtreeSizesAfterChanges_Approach3().findSubtreeSizes([-1, 0, 0, 1, 1, 1], 'abaabc') == [6, 3, 1, 1, 1, 1]


def test_example2():
    assert Solution3331_FindSubtreeSizesAfterChanges_Approach3().findSubtreeSizes([-1, 0, 4, 0, 1], 'abbba') == [5, 2, 1, 1, 1]
