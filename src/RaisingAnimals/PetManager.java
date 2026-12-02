package RaisingAnimals;

import java.util.ArrayList;
import java.util.List;

public class PetManager {

	private List<Pet> petList = new ArrayList<>();


	private Pet currentPet;
	private int nextPetId = 1;

	// 반려동물 입양
	public void addPet(String name, String type) {

		for(Pet pet : petList) {
			if(pet.getName().equals(name)) {
				System.out.println("이름이 같습니다. 다른이름으로 지어주세요.");
			return;
			}
			
		}
		Pet pet = new Pet(nextPetId, name, type);

		petList.add(pet);

		System.out.println(name +"("+ type +")"+" 입양을 완료하였습니다.");
		System.out.println(name + "("+ type +")"+": 주인님 고마워요~행복하게 잘 지내요~");

		nextPetId++;
	}

	// 반려동물 검색
	public Pet findPet(int petId) {

		for (Pet pet : petList) {
			if (pet.getPetId() == petId) {
				return pet;
			}
		}
		return null;
	}

	// 반려동물 선택
	public void selectPet(int petId) {

		Pet pet = findPet(petId);

		if (pet == null) {
			System.out.println("해당 반려동물이 없습니다");
			return;
		}
		currentPet = pet;

		System.out.println(currentPet.getName() + "("+currentPet.getType() +")" + "를(을) 선택했습니다.");
		System.out.println(currentPet.getName() + "("+currentPet.getType() +")" + ": 오늘의 주인공은 나야나~나야나~");

	}

	public Pet getCurrentPet() {
		return currentPet;
	}

	// 전체 반려동물 출력
	public void printPetList() {
		System.out.println("====== 반려동물 리스트 ======");
		if (petList.isEmpty()) {
			System.out.println("입양한 반려동물이 없습니다.");
			return;
		}
		for (Pet pet : petList) {
			System.out.println(pet.getPetId() + "." + pet.getName() + "(" + pet.getType() + ")");
		}
	}
	
	public List<Pet> getPetList() {
		return petList;
	}

	public int getNextPetId() {
		return nextPetId;
	}

	public void setPetList(List<Pet> petList) {
		this.petList = petList;
	}

	// 저장 데이터 등록
	public void loadPet(Pet pet) {
		petList.add(pet);

		if (pet.getPetId() >= nextPetId) {
			nextPetId = pet.getPetId() + 1;
		}

	}

}
