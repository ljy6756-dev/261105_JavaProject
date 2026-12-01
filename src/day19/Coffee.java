package day19;

public enum Coffee {
	AMERICANO(2000),
	LATTE(3000),
	MOCHA(4500),
	CAPUCCINO(5000);
	
	private final int p;
	
	Coffee(int p){
		this.p = p;
	}

	public int getP() {
		return p;
	}
	

}
