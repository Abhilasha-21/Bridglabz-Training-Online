public class prob2_BankDepositAudit {
    public static void main(String[] args) {

        int[] deposits = {500, 0, 1200, 99999, 300};

        int total = 0;

        for (int i = 0; i < deposits.length; i++) {

            int amount = deposits[i];

            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            total = total + amount;

            System.out.println("Counted slip: Rs " + amount);
        }

        System.out.println("Audited Valid Total: Rs " + total);
    }
}
