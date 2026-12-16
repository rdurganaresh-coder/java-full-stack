import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2434_using_a_robot_to_print_the_lexicographically_smallest_string/python'))

import pytest

from Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1 import Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1


def test_example1():
    assert Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1().robotWithString('zza') == 'azz'


def test_example2():
    assert Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1().robotWithString('bac') == 'abc'


def test_example3():
    assert Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1().robotWithString('bdda') == 'addb'
