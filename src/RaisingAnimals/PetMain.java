package RaisingAnimals;

import java.util.Scanner;

public class PetMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		
		PetManager manager = new PetManager();
		PetAction action = new PetAction();
		PetFileManager fileManager = new PetFileManager();
		
//		fileManager.loadPats(manager);
		
		while(true) {
			
			System.out.println("┌─────────────────────────────┐");
			System.out.println("        나의 반려동물 키우기");
			System.out.println("└─────────────────────────────┘");
			System.out.println();
			
			System.out.println("1. 반려동물 입양하기 | 2. 반려동물 선택하기");
			System.out.println("3. 반려동물 상태확인 | 4. 반려동물 밥 주기 | 5. 반려동물 놀아주기");
			System.out.println("6. 반려동물 훈련하기 | 7. 반려동물 씻기기 | 8. 반려동물 잠재우기");
			System.out.println("9. 반려동물 목록확인 | 10. 게임 저장하기");
			System.out.println("0. 게임 종료");
			
			System.out.println("매뉴 선택 >");
			
			int menu;
			
			try {menu = Integer.parseInt(scan.nextLine());
				
			} catch (NumberFormatException e) {
				System.out.println("숫자를 입력해주세요.");
				continue;
				// TODO: handle exception
			}
			
			switch(menu) {
			
			case 1 : 
				System.out.println("반려동물 이름>");
				String name = scan.nextLine();
				
				System.out.println("1. 강아지: 날 감당할 수 있나?");
				System.out.println("2. 고양이: 나의 집사가 되어라");
				System.out.println("3. 앵무새: 내가 더 똑똑할 것 같은데..");
				System.out.println("4. 도마뱀: 슈로록 츄루릅");
				System.out.println("5. 개구리: 나 울면 비온다");
				System.out.println("6. 금붕어: 내이름은 금..내이름은 금..");
				System.out.println("7. 거미: 친구라도 될걸~아차차");
				System.out.println("8. 새우: 에이~소금은 아직 아니지~");
				
				System.out.println("종류 선택>");
				String selec = scan.nextLine();
				
				String type = "";
				
				switch(selec) {
				case "1": type = "강아지"; break;
				case "2": type = "고양이"; break;
				case "3": type = "앵무새"; break;
				case "4": type = "도마뱀"; break;
				case "5": type = "개구리"; break;
				case "6": type = "금붕어"; break;
				case "7": type = "거미"; break;
				case "8": type = "새우"; break;
				default : 
					System.out.println("잘못된 선택입니다.");
					continue;
				}
				
				manager.addPet(name, type);
				break;
				
			case 2 : 
				manager.printPetList();
				System.out.println("선택할 반려동물 번호>");
				try {
					int petId = Integer.parseInt(scan.nextLine());
					manager.selectPet(petId);
				} catch (NumberFormatException e) {
					// TODO: handle exception
					System.out.println("번호를 입력해주세요.");
				}
				break;
				
			case 3 : 
				manager.getCurrentPet().printInfo();
				break;
				
			case 4 : 
				if(manager.getCurrentPet() == null) {
					System.out.println("반려동물을 선택해주세요.");
					break;
				}
				
				action.feed(manager.getCurrentPet());
				break;
			
			case 5 : if(manager.getCurrentPet() == null) {
				System.out.println("반려동물을 선택해주세요.");
				break;
			}
			
			    action.play(manager.getCurrentPet());
				break;
			
			case 6 : if(manager.getCurrentPet() == null) {
				System.out.println("반려동물을 선택해주세요.");
				break;
			}
			    action.training(manager.getCurrentPet());
				break;
				
			case 7 : if(manager.getCurrentPet() == null) {
				System.out.println("반려동물을 선택해주세요.");
				break;
			}
			    action.bath(manager.getCurrentPet());
				break;
				
			case 8 : 
				if(manager.getCurrentPet() == null) {
					System.out.println("반려동물을 선택해주세요.");
					break;
			}
				action.sleep(manager.getCurrentPet());
				break;
			
			case 9 : 
				manager.printPetList();
				break;
			
			case 10 : 
				fileManager.savePets(manager);
				break;
			
			case 0 : 
				fileManager.savePets(manager);
				System.out.println("게임을 종료합니다.");
				
				scan.close();
				
				return;
			
			default : System.out.println("잘못된 메뉴입니다.");
			}
		}
	}
}
