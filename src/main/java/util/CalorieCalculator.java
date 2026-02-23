package util;

public class CalorieCalculator {

    public double calculate(int count, int burnRate) {
        return count * burnRate * 0.5;
    }
}