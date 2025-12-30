package studentManagementSystem;

public class GradeCalculator {

    public double calculateAverage(int[] marks) {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return (double) sum / marks.length;
    }


}
