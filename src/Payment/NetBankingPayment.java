package Payment;

public class NetBankingPayment extends Pay {
	@Override
	public void pay(double amount) {
		System.out.println("NetBanking Payment Successful");
		System.out.println("Amount Paid:" +amount);
	}

}
