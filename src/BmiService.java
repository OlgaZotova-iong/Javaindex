public class BmiService {
    public int calculate(double weightInKg, double heightInMeters) {
        // Формула для расчета BMI: weight / (height * height)
        double index = weightInKg / (heightInMeters * heightInMeters);
        return (int) index; // Приведение к целому числу
    }
}
