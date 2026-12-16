import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2201_count_artifacts_that_can_be_extracted/python'))

import pytest

from Solution2201_CountArtifactsThatCanBeExtracted import Solution2201_CountArtifactsThatCanBeExtracted


def test_example1():
    assert Solution2201_CountArtifactsThatCanBeExtracted().digArtifacts(2, [[0, 0, 0, 0], [0, 1, 1, 1]], [[0, 0], [0, 1]]) == 1


def test_example2():
    assert Solution2201_CountArtifactsThatCanBeExtracted().digArtifacts(2, [[0, 0, 0, 0], [0, 1, 1, 1]], [[0, 0], [0, 1], [1, 1]]) == 2
