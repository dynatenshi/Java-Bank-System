public class BankAccount{
    int sum;
    AccountInfo accInfo;

    BankAccount(AccountInfo accInfo) {
        this.accInfo = accInfo;
        this.sum = 0;
    }

    <T>BankAccount(AccountInfo accInfo, T sum) {
        this.accInfo = accInfo;
        if (sum instanceof String) {
            this.sum = Integer.parseInt((String)sum);
        } else if (sum instanceof Integer) {
            this.sum = (Integer)sum;
        } else {
            this.sum = 0;
        }
    }

    public Integer getSum() {
        return this.sum;
    }

    public void setSum(int sum) {
        if (sum <= 0) {
            System.out.println("Сумма не может быть меньше 0");
            return;
        }
        this.sum = sum;
    }

    public String getName() {
        return accInfo.getName();
    }

    public Integer getId() {
        return accInfo.getId();
    }
}
