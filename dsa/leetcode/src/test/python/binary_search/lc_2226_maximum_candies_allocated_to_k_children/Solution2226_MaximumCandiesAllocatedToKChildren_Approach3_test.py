import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2226_maximum_candies_allocated_to_k_children/python'))

import pytest

from Solution2226_MaximumCandiesAllocatedToKChildren_Approach3 import Solution2226_MaximumCandiesAllocatedToKChildren_Approach3


def test_example1():
    assert Solution2226_MaximumCandiesAllocatedToKChildren_Approach3().maximumCandies([5, 8, 6], 3) == 5


def test_example2():
    assert Solution2226_MaximumCandiesAllocatedToKChildren_Approach3().maximumCandies([2, 5], 11) == 0
