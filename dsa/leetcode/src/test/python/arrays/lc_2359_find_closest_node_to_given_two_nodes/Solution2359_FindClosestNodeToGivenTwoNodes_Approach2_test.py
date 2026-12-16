import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2359_find_closest_node_to_given_two_nodes/python'))

import pytest

from Solution2359_FindClosestNodeToGivenTwoNodes_Approach2 import Solution2359_FindClosestNodeToGivenTwoNodes_Approach2


def test_example1():
    assert Solution2359_FindClosestNodeToGivenTwoNodes_Approach2().closestMeetingNode([2, 2, 3, -1], 0, 1) == 2


def test_example2():
    assert Solution2359_FindClosestNodeToGivenTwoNodes_Approach2().closestMeetingNode([1, 2, -1], 0, 2) == 2
