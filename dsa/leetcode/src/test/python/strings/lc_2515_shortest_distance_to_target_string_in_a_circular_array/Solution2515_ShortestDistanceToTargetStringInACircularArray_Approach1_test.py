import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2515_shortest_distance_to_target_string_in_a_circular_array/python'))

import pytest

from Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1 import Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1


def test_example1():
    assert Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1().closestTarget(['hello', 'i', 'am', 'leetcode', 'hello'], 'hello', 1) == 1


def test_example2():
    assert Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1().closestTarget(['a', 'b', 'leetcode'], 'leetcode', 0) == 1


def test_example3():
    assert Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1().closestTarget(['i', 'eat', 'leetcode'], 'ate', 0) == -1
