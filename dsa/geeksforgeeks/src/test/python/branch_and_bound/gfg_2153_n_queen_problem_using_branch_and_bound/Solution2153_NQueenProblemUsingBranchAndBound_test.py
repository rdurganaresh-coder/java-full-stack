import sys
from pathlib import Path

import pytest

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/gfg/branch_and_bound/gfg_2153_n_queen_problem_using_branch_and_bound/python'))

import Solution2153_NQueenProblemUsingBranchAndBound


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
