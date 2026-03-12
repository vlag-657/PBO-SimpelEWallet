import java.util.Scanner;

class digwallet {

    private int balance;
    private String owner;

    public digwallet(int balance, String owner){
        if(balance < 0){
            this.balance = 0;
        } else {
            this.balance = balance;
        }
        this.owner = owner;
    }

    public String getOwner(){
        return owner;
    }

    public void deposit(int amount){
        if(amount <= 0){
            System.out.println("jumlah deposit tidak valid");
        } else {
            balance += amount;
            System.out.println("deposit berhasil");
        }
    }

    public void withdraw(int amount){
        if(amount <= 0){
            System.out.println("jumlah penarikan tidak valid");
        }
        else if(amount > balance){
            System.out.println("saldo tidak cukup");
        }
        else{
            balance -= amount;
            System.out.println("penarikan berhasil");
        }
    }

    public void dispBal(){
        System.out.println("saldo: Rp " + balance);
    }

    public void menu(){
        System.out.println("\nMenu:");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Saldo");
        System.out.println("4. Keluar");
    }

    public static void main(String[] args){

        digwallet wallet = new digwallet(0, "Adistya");
        Scanner input = new Scanner(System.in);

        while(true){

            wallet.menu();
            System.out.print("Pilih: ");
            int pilih = input.nextInt();

            if(pilih == 1){
                System.out.print("jumlah deposit: Rp ");
                int amount = input.nextInt();
                wallet.deposit(amount);
            }
            else if(pilih == 2){
                System.out.print("jumlah tarik: Rp ");
                int amount = input.nextInt();
                wallet.withdraw(amount);
            }
            else if(pilih == 3){
                System.out.println("owner: " + wallet.getOwner());
                wallet.dispBal();
            }
            else if(pilih == 4){
                System.out.println("Terima kasih");
                break;
            }
            else{
                System.out.println("pilihan tidak valid");
            }
        }

        input.close();
    }
}