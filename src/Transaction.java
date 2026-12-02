public class Transaction {
        private final String type;
        private final double amount;

        public String getType(){
            return type;
        }
        public double getAmount(){
            return amount;
        }

        Transaction(String type, double amount){
            this.type = type;
            this.amount = amount;
        }
        public void displayTransaction(){
            System.out.println("Type: "+ type);
            System.out.println("Amount: "+ amount);
        }
    }

