public class Person {

    private String name;
    private Problem[] problems;
    private int numberOfProblems;

    public Person(String name, int size) {
        this.name = name;
        problems = new Problem[size];
    }

    public void addProblem(Problem problem) {

        if (numberOfProblems < problems.length) {
            problems[numberOfProblems] = problem;
            numberOfProblems++;
        } else {
            System.out.println("Your problem list is full.");
        }
    }

    public void solveProblem(String problemName) {

        for (int index = 0; index < numberOfProblems; index++) {

            if (problems[index].getName().equalsIgnoreCase(problemName)) {
                problems[index].solveProblem();
                System.out.println("Problem solved successfully.");
                return;
            }
        }

        System.out.println("Problem not found.");
    }

    public void recountProblems() {

        System.out.println("Unsolved problems belonging to " + name);

        for (int index = 0; index < numberOfProblems; index++) {

            if (!problems[index].isSolved()) {
                System.out.println(problems[index].getName());
            }
        }
    }
}