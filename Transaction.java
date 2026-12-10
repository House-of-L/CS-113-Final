public class Transaction{
	private double amount;
	private String name;
	private String desc;
	private AccountLike from;
	private AccountLike to;

	public Transaction(double amount,String name,String desc){

		this.amount = amount;
		this.name = name;
		this.desc = desc;
		this.from = null;
		this.to = null;
	}
	public Transaction(double amount,String name,String desc,AccountLike from, AccountLike to){

		this.amount = amount;
		this.name = name;
		this.desc = desc;
		this.from = from;
		this.to = to;
	}
	public double getAmount(){return this.amount;}
	public String getName(){return this.name;}
	public String getDesc(){return this.desc;}
	public AccountLike getOriginAccount(){
		if(this.from != null){
			return this.from;
		}
		else{
			throw new MissingAccountException("Transaction has no origin");
		}
	}
	public AccountLike getDestinationAccount(){
		if(this.to != null){
			return this.to;
		}
		else{
			throw new MissingAccountException("Transaction has no destination");
		}
	}
}
