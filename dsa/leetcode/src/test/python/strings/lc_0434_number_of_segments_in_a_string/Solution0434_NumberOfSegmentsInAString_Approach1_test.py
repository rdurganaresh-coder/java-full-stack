import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0434_number_of_segments_in_a_string/python'))

import pytest

from Solution0434_NumberOfSegmentsInAString_Approach1 import Solution0434_NumberOfSegmentsInAString_Approach1


def test_example1():
    assert Solution0434_NumberOfSegmentsInAString_Approach1().countSegments('Hello, my name is John') == 5


def test_example2():
    assert Solution0434_NumberOfSegmentsInAString_Approach1().countSegments('Hello') == 1
