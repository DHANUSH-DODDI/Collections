package ExceptionHandling;

class Amount{
    private String currency;
    private int amount;
    public Amount(String currency, int amount){
        this.currency = currency;
        this.amount = amount;

    }

    public void add(Amount other) throws CurrenciesDoNoMatchException{
        if(!this.currency.equals(other.currency)){
            //throw new Exception("Currencies don't match");
            throw new CurrenciesDoNoMatchException("Currencies do not match");
        }
        this.amount += other.amount;
    }
    public String toString(){
        return amount + " " + currency;
    }
}

class CurrenciesDoNoMatchException extends Exception{
    public CurrenciesDoNoMatchException(String message){
        super(message);
    }

}
public class ThrowingExceptionRunner {
    public static void main(String[] args) throws CurrenciesDoNoMatchException {
        Amount amount1 = new Amount("USD", 1);
        Amount amount2 = new Amount("EUR", 2);
        amount1.add(amount2);
        System.out.println(amount1);
    }



}
