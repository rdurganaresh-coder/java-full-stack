import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3008_find_beautiful_indices_in_the_given_array_ii/python'))

import pytest

from Solution3008_FindBeautifulIndicesInTheGivenArrayIi import Solution3008_FindBeautifulIndicesInTheGivenArrayIi


def test_example1():
    assert Solution3008_FindBeautifulIndicesInTheGivenArrayIi().beautifulIndices('isawsquirrelnearmysquirrelhouseohmy', 'my', 'squirrel', 15) == [16, 33]


def test_example2():
    assert Solution3008_FindBeautifulIndicesInTheGivenArrayIi().beautifulIndices('abcd', 'a', 'a', 4) == [0]
