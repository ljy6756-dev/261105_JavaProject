package RaisingAnimals;

public class Pet {
	// 정보
	private int petId;
	private String name;
	private String type;

	// 상태
	private int hunger; // 배고픔
	private int happiness; // 행복
	private int health; // 건강
	private int cleanliness; // 청결
	private int fatigue; // 피로도

	private int level = 1;
	private int exp = 0;

	public Pet() {
	}

	public Pet(int petId, String name, String type) {
		this.petId = petId;
		this.name = name;
		this.type = type;

		// 상태값
		this.hunger = 50;
		this.happiness = 50;
		this.health = 100;
		this.cleanliness = 100;
		this.fatigue = 0;
		this.level = 1;

	}

	// 상태값을 0~100으로 제한
	private int limit(int value) {
		if (value < 0) {
			return 0;
		}
		if (value > 100) {
			return 100;
		}
		return value;
	}

	// 경험치 획득
	public void addExp(int amount) {
		exp += amount;

		System.out.println(name + "경험치 + " + amount + "Exp 획득");

		// 레벨업
		while (exp >= level * 100) {

			exp -= level * 100;

			level++;

			System.out.println(getName() + "레벨업!");
			System.out.println(getName() + "의 레벨이 " + level + "이(가) 되었습니다");
		
		}

		}
	

	// 상태변경 메서드
	public void cgHunger(int value) {
		hunger = limit(hunger + value);
	}

	public void cgHappiness(int value) {
		happiness = limit(happiness + value);
	}

	public void cgHealth(int value) {
		health = limit(health + value);
	}

	public void cgCleanliness(int value) {
		cleanliness = limit(cleanliness + value);
	}

	public void cgFatigue(int value) {
		fatigue = limit(fatigue + value);
	}

	public void printInfo() {
		System.out.println("======펫정보====== ");
		System.out.println("아이디: " + petId);
		System.out.println("이름: " + name);
		System.out.println("종류: " + type);
		System.out.println("레벨: " + level);
		System.out.println("경험치 : " + exp + " / " + (level * 100));

		System.out.println();

		System.out.println("======펫상태======");
		System.out.println("배고픔: " + hunger);
		System.out.println("행복: " + happiness);
		System.out.println("건강: " + health);
		System.out.println("청결: " + cleanliness);
		System.out.println("피로: " + fatigue);
		System.out.println();

	}

	public int getPetId() {
		return petId;
	}

	public String getName() {
		return name;
	}

	public String getType() {
		return type;
	}

	public int getHunger() {
		return hunger;
	}

	public int getHappiness() {
		return happiness;
	}

	public int getHealth() {
		return health;
	}

	public int getCleanliness() {
		return cleanliness;
	}

	public int getFatigue() {
		return fatigue;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public int getExp() {
		return exp;
	}

}
