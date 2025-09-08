public class TaskFour {
    public static void main(String[] args) {
        int euros = 81;
        float rate = 1.3751F;
        double sum = (euros*rate);

        System.out.println("Euros for exchange: "+euros);
        System.out.println("Exchange rate: "+rate);
        System.out.println(euros + " euros at an exchange rate of " + rate+" is " +
                Math.round(sum*100)/100.0 + " U.S. dollars.");
    }
}
