package Workshop7;

public class GradeCalculator {
    public int calculateAverage(int[] grades) {
        int sum = 0;
        for(int grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }
}
