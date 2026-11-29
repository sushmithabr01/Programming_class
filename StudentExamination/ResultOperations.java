public interface ResultOperations {

    void insertResult(StudentResult s);

    void retrieveResult(int studentId);

    void updateMarks(int resultId, int marks);

    void deleteResult(int resultId);

    void displayAbove80();

    void calculateAverage();

    void displayHighestMarks();
}