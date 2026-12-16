import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0769_max_chunks_to_make_sorted/python'))

import pytest

from Solution0769_MaxChunksToMakeSorted_Approach3 import Solution0769_MaxChunksToMakeSorted_Approach3


def test_example1():
    assert Solution0769_MaxChunksToMakeSorted_Approach3().maxChunksToSorted([4, 3, 2, 1, 0]) == 1


def test_example2():
    assert Solution0769_MaxChunksToMakeSorted_Approach3().maxChunksToSorted([1, 0, 2, 3, 4]) == 4
