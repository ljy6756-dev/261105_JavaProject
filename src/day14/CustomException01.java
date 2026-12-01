package day14;

public class CustomException01 {

	public static void main(String[] args) {
		// passwordException
		passwordTest pt = new passwordTest();
		
		String password1 = null;
		String password2 = "abc";
		String password3 = "abcdefg";
		String password4 = "abc1234";
		String password5 = "abcd123!!";
		try {
			
			pt.setPassword(password5);
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
System.out.println("테스트 종료");
	}

}

class passwordTest{
	/* - 비밀번호 null일 수 없음.
	 * - 길이는 5자 이상
	 * - 영문자, 숫자, 특수문자1개 이상 포함 => 정규표현식
	 * - 정규표현식 RegExp 
	 * /^(?=.*[a-zA-Z])(?=.*[!@#$%^*+=-])(?=.*[0-9]).{8,15}$/
	 */
	
	private String password;

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) throws PasswordException {
		// exception 조건을 처리
		if(password ==null) {
			throw new PasswordException("비밀번호는 null일 수 없습니다");
		}
		if(password.length() <5) {
			throw new PasswordException("비밀번호의 길이가 5자 이하입니다");
		}
		if(!password.matches("^(?=.*[a-zA-Z])(?=.*\\d)(?=.*[!@#$%^&*()])[a-zA-Z\\d!@#$%^&*()]+$"));{
			throw new PasswordException("비밀번호 형식에 맞지 않습니다.");
			
		}
	}
	

}