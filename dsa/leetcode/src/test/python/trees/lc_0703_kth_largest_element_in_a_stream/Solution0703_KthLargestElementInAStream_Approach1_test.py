import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0703_kth_largest_element_in_a_stream/python'))

import pytest

from Solution0703_KthLargestElementInAStream_Approach1 import Solution0703_KthLargestElementInAStream_Approach1


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
