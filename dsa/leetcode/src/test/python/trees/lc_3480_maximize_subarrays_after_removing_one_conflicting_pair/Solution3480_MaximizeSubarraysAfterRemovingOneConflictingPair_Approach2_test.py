import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3480_maximize_subarrays_after_removing_one_conflicting_pair/python'))

import pytest

from Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2 import Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2


def test_example1():
    assert Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2().maxSubarrays(4, [[2, 3], [1, 4]]) == 9


def test_example2():
    assert Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2().maxSubarrays(5, [[1, 2], [2, 5], [3, 5]]) == 12
