import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3006_find_beautiful_indices_in_the_given_array_i/python'))

import pytest

from Solution3006_FindBeautifulIndicesInTheGivenArrayI import Solution3006_FindBeautifulIndicesInTheGivenArrayI


def test_example1():
    assert Solution3006_FindBeautifulIndicesInTheGivenArrayI().beautifulIndices('isawsquirrelnearmysquirrelhouseohmy', 'my', 'squirrel', 15) == [16, 33]


def test_example2():
    assert Solution3006_FindBeautifulIndicesInTheGivenArrayI().beautifulIndices('abcd', 'a', 'a', 4) == [0]
