package day19;

//enum : 문서 상태
enum DoumentStatus{
	DRAFT{

		@Override
		public String getMessage() {
			// 문서 초안 요청 상태
			return "문서가 초안 상태입니다. 수정이 가능합니다.";
		}
		
	}, 
	IN_REVIEW {
		@Override
		public String getMessage() {
			// 문서 검토 상태
			return "문서가 검토 중입니다. 수정이 불가능합니다.";
		}
	},
	APPROVED {
		@Override
		public String getMessage() {
			// 승인상태
			return "문서가 승인 되었습니다.";
		}
	},
	REJECTED {
		@Override
		public String getMessage() {
			// 반려상태
			return "문서가 반려 되었습니다. 다시 작성해주세요.";
		}
	};
	
	// 각 상태마다 리턴할 메시지를 구현
	public abstract String getMessage(); // 추상메서드
	
	// 멤버변수가 있다면 생성자는 필수!!
}

class Doucment{
	private String title;
	private DoumentStatus status;
	
	public Doucment(String title, DoumentStatus status) {
		this.title = title;
		this.status = status;
	}
	
	// 출력 메서드
	public void print() {
		System.out.println("["+title+"] 상태 : "+status);
		System.out.println("-> "+ status.getMessage());
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public DoumentStatus getStatus() {
		return status;
	}

	public void setStatus(DoumentStatus status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Doucment [title=" + title + ", status=" + status + "]";
	}
	
}



public class Enum03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Doucment d = new Doucment("기획안", DoumentStatus.DRAFT);
		d.print();
		
		d.setStatus(DoumentStatus.IN_REVIEW);
		d.print();
		
		d.setStatus(DoumentStatus.APPROVED);
		d.print();
		
		d.setStatus(DoumentStatus.REJECTED);
		d.print();

	}

}
