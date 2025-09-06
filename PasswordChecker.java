public class PasswordChecker {

    private Integer minLength = null;
    private Integer maxRepeats = null;

    public void setMinLength(int minLength) {
        if (minLength < 0) {
            throw new IllegalArgumentException("Минимальная длина не может быть отрицательной");
        }
        this.minLength = minLength;
    }

    public void setMaxRepeats(int maxRepeats) {
        if (maxRepeats <= 0) {
            throw new IllegalArgumentException("Максимальное число повторений должно быть больше 0");
        }
        this.maxRepeats = maxRepeats;
    }

    public boolean verify(String password) {
        if (minLength == null || maxRepeats == null) {
            throw new IllegalArgumentException("Настройки minLength и maxRepeats должны быть установлены перед проверкой");
        }

        if (password.length() < minLength) {
            return false;
        }

        int count = 1; // начинаем с 1, так как первый символ уже считается
        char previousLetter = 0;

        for (char letter : password.toCharArray()) {
            if (letter == previousLetter) {
                count++;
                if (count > maxRepeats) {
                    return false;
                }
            } else {
                count = 1;

            }
            previousLetter = letter;
        }

        return true;
    }
}