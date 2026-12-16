import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0768_max_chunks_to_make_sorted_ii/python'))

import pytest

from Solution0768_MaxChunksToMakeSortedIi import Solution0768_MaxChunksToMakeSortedIi


def test_example1():
    assert Solution0768_MaxChunksToMakeSortedIi().maxChunksToSorted([5, 4, 3, 2, 1]) == 1


def test_example2():
    assert Solution0768_MaxChunksToMakeSortedIi().maxChunksToSorted([2, 1, 3, 4, 4]) == 4
