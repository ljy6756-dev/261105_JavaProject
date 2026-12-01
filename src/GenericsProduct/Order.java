package GenericsProduct;

public class Order<K, V extends Number> extends Product<K, V> {

	private int count;
	private int total;
	
	public Order(K menu, V price, int count) {
		super(menu, price);
		this.count = count;
		totalPrice();
	}
	public Order(Product<K,V> p, int count) {
		super(p.getMenu(),p.getPrice());
		this.count = count;
		totalPrice();
	}
	
	//출력 print()/ 메뉴 가격 토탈 한번에 나올 수 있게
	public void print()	{
		System.out.println(super.getMenu() + "\t"+ super.getPrice()+ "원" + "\t" + this.count +"개"+"\t" + this.total+"원");
	}
	
	public void totalPrice() {
		this.total = super.getPrice().intValue() * this.count;
		
	}
	
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
		totalPrice();
	}
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}

	
	
	

	
	
	
}
