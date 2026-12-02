package RaisingAnimals;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class PetFileManager {

	private final String fileName = "pets.txt";

	// 반려동물 정보 저장
	public void savePets(PetManager manager) {

		try (FileWriter fw = new FileWriter(fileName)) {
			for (Pet pet : manager.getPetList()) {
				
				
				fw.write(pet.getPetId() + ", " + pet.getName() + ", " + pet.getType() + ", " + pet.getHunger() + ", "
						+ pet.getHappiness() + ", " + pet.getHealth() + ", " + pet.getCleanliness() + ", "
						+ pet.getFatigue() + ", " + pet.getLevel() + "\n");
			}
			System.out.println("저장완료!");

		} catch (IOException e) {
			System.err.println("정보 저장 중 오류가 발생했습니다.");
			e.printStackTrace();
			// TODO: handle exception
		}

	}

	// 동물 정보 불러오기
	public void loadPats(PetManager manager) {
		try {
			BufferedReader br = new BufferedReader(new FileReader(fileName));

			String line;

			while ((line = br.readLine()) != null) {
				String[] data = line.split(",");

				// 정보
				int petId = Integer.parseInt(data[0]);
				String name = data[1];
				String type = data[2];

				Pet pet = new Pet(petId, name, type);

				// 상태
				pet.cgHunger(Integer.parseInt(data[3]) - pet.getHunger());
				pet.cgHappiness(Integer.parseInt(data[4]) - pet.getHappiness());
				pet.cgHealth(Integer.parseInt(data[5]) - pet.getHealth());
				pet.cgCleanliness(Integer.parseInt(data[6]) - pet.getCleanliness());
				pet.cgFatigue(Integer.parseInt(data[7]) - pet.getFatigue());
				pet.setLevel(Integer.parseInt(data[8]));

				manager.loadPet(pet);
			}

			System.out.println("저장된 반려동물을 데려왔습니다.");
			System.out.println("좋아! 오늘도 잘 부탁해!");

		} catch (IOException e) {
			System.out.println("저장된 정보가 없습니다. 새 게임을 시작합니다.");
			e.printStackTrace();
			// TODO: handle exception
		}
	}

	public String getFileName() {
		return fileName;
	}

}
