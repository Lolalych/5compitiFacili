public class ContaPositivi {
    public static void main(String[] args) {
        int[] numbers = {4, -2, 10, -5, 7, 0};

        int positiveN = 0;
        for(int i = 0; i < numbers.length; i ++){
            if (numbers[i] > 0){
                positiveN++;
            }
        }
        System.out.printf("Ci sono %d numeri positivi", positiveN);
    }
}
