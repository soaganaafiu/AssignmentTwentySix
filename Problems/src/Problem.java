public class Problem {

    private String name;
    private String description;
    private ProblemType type;
    private boolean isSolved;

    public Problem(String name, ProblemType type) {
        this.name = name;
        this.type = type;
        isSolved = false;
    }

    public void solveProblem() {
        isSolved = true;
    }

    public boolean isSolved() {
        return isSolved;
    }

    public String getName() {
        return name;
    }

    public ProblemType getType() {
        return type;
    }
}