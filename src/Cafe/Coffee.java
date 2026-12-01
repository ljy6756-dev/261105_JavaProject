package Cafe;

public class Coffee {
    // 멤버변수 : 메뉴명, 가격, 옵션, 옵션가격, 수량

	    // 메뉴명, 기본가격, 옵션, 옵션가격, 수량
	    private String menu;
	    private int price;
	    private String option;
	    private int optionPrice;
	    private int count;

	    public Coffee() {}
	    // 생성자
	    public Coffee(String menu, String option, int optionPrice) {
	        this.menu = menu;
	        this.price = 2000;
	        this.option = option;
	        this.optionPrice = optionPrice;
	    }

	    // 메뉴명
	    public String getMenu() {
	        return menu;
	    }

	    // 옵션
	    public String getOption() {
	        return option;
	    }

	    // 수량
	    public void setCount(int count) {
	        this.count = count;
	    }

	    public int getCount() {
	        return count;
	    }

	    // 개당 가격
	    public int getUnitPrice() {
	        return price + optionPrice;
	    }

	    // 총 금액
	    public int getTotalPrice() {
	        return getUnitPrice() * count;
	    }

	}