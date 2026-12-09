package ra.edu;

import org.springframework.stereotype.Service;

@Service
public class BmiService {

    public BmiResult calculate(double weightKg, double heightCm) {
        if (!isPositiveFinite(weightKg)) {
            throw new IllegalArgumentException("Cân nặng phải là số dương");
        }
        if (!isPositiveFinite(heightCm)) {
            throw new IllegalArgumentException("Chiều cao phải là số dương");
        }

        double heightMeters = heightCm / 100.0;
        double bmi = weightKg / (heightMeters * heightMeters);
        String category;

        if (bmi < 18.5) {
            category = "Thiếu cân";
        } else if (bmi < 25.0) {
            category = "Bình thường";
        } else if (bmi < 30.0) {
            category = "Thừa cân";
        } else {
            category = "Béo phì";
        }

        return new BmiResult(roundOneDecimal(bmi), category);
    }

    private boolean isPositiveFinite(double value) {
        return Double.isFinite(value) && value > 0;
    }

    private double roundOneDecimal(double value) {
        return Math.round(value * 10.0) / 10.0;
    }

    public record BmiResult(double bmi, String category) {
    }
}
