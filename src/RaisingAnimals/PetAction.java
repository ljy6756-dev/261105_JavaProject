package RaisingAnimals;

public class PetAction {

	// 밥주기
	public void feed(Pet pet) {
		pet.cgHunger(-20);
		pet.cgHappiness(5);
		pet.cgHealth(5);

		System.out.println(pet.getName() + "에게 밥을 주었습니다.");
		System.out.println(pet.getName() + ": 주인님 너무 맛있어요~");
		System.out.println("배고픔 -20, 행복 +5, 건강 +5 획득");

		pet.addExp(15);
	}

	// 놀아주기
	public void play(Pet pet) {
		if (pet.getFatigue() >= 90) {
			System.out.println(pet.getName() + "는(은) 너무 피곤해서 놀 수 없습니다.");
			return;
		}

		pet.cgHunger(10);
		pet.cgHappiness(15);
		pet.cgHealth(5);
		pet.cgCleanliness(-5);
		pet.cgFatigue(15);

		System.out.println(pet.getName() + "와 신나게 놀았습니다.");
		System.out.println(pet.getName() + ": 주인님 더 놀고싶어요~");
		System.out.println("배고픔 +10, 행복 +15, 건강 +5 청결 -5, 피로 +15 획득");
		
		pet.addExp(25);
	}
	
	//훈련하기
	public void training(Pet pet) {
		if(pet.getFatigue() >=80) {
			System.out.println(pet.getName() + "는(은) 피곤해서 훈련을 할 수가 없습니다.");
		    return;
		}
		
		pet.cgHunger(10);
		pet.cgCleanliness(-10);
		pet.cgFatigue(20);
		
		System.out.println(pet.getName() + "와 열심히 훈련했습니다.");
		System.out.println(pet.getName() + ": 주인님 훈련은..한번만...");
		System.out.println("배고픔 +10, 청결 -10, 피로 +20 획득");
		
		pet.addExp(30);
	}

	// 씻기
	public void bath(Pet pet) {
		if (pet.getCleanliness() <= 10) {
			System.out.println(pet.getName() + "의 몸이 너무 더럽습니다.");
			System.out.println(pet.getName() + ": 주인님도 더러워져볼래?.");
		}

		pet.cgCleanliness(30);
		pet.cgHappiness(5);
		pet.cgHealth(5);
		pet.cgFatigue(5);

		System.out.println(pet.getName() + "가 반짝반짝 깨끗해졌습니다.");
		System.out.println(pet.getName() + ": 음~스멜~주인님 고마워요~");
		System.out.println("청결 +30, 행복 +5, 건강 +5, 피로 +5 획득");
		
		pet.addExp(10);
	}

	// 잠자기
	public void sleep(Pet pet) {

		pet.cgHappiness(10);
		pet.cgHealth(10);
		pet.cgFatigue(-30);

		System.out.println(pet.getName() + "가 잠들었습니다. 잘자요~");
		System.out.println(pet.getName() + ": 주인님 같이자요~ zZ");
		System.out.println("행복 +10, 건강 +10, 피로 -30 획득");
		
		pet.addExp(15);
	}

}
