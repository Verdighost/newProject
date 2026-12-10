package StatMath;

public class Statistics {
    public double average(double[] values) {
        double sum = 0;
        for (double value : values){
            sum += value;
        }
        return sum / values.length;
    }

    public double standardDeviation(double[] values) {
        int length = values.length;
        double avg = average(values);
        double sum = 0;
        for (int i = 0; i < length; i++) {
            sum += Math.pow((values[i] - avg), 2); 
        }
        double std = Math.sqrt(sum / (length - 1));
        return std;
    }
}
 