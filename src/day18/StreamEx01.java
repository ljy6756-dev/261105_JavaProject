package day18;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StreamEx01 {

	public static void main(String[] args) {
		// class 생성 Student(이름, 점수)
		
		// List<Student> list 
		// 10명의 학생 추가
		List<Student> list = new ArrayList<>();
		list.add(new Student("홍길동", 89));
		list.add(new Student("김순이", 56));
		list.add(new Student("이동길", 34));
		list.add(new Student("박순찬", 78));
		list.add(new Student("짱구", 23));
		list.add(new Student("짱아", 90));
		list.add(new Student("둘리", 78));
		list.add(new Student("도우너", 98));
		list.add(new Student("또치", 65));
		
		// stream 구성해서 출력 => forEach()
		list.stream().forEach(n-> {
			String name = n.getName();
			int score = n.getScore();
			System.out.println(name+":"+score);
		});
		
		// 모든 학생의 점수 합계  sum()  int로 변환
		// n : Student (name, score)
		int sum = list.stream().mapToInt(n -> n.getScore()).sum();
		System.out.println(sum);
		
		// 모든 학생의 인원수  count()
		long count = list.stream().count();
		System.out.println(count);
		
		// 점수가 80점 이상인 학생 수 filter() count()
		long count2 = list.stream().filter(n -> n.getScore() >= 80).count();
		System.out.println(count2);
		
		// 이름순으로 정렬하여 출력
		list.stream().sorted(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		}).forEach(n-> System.out.println(n));
		
		System.out.println("---------------");
		
		// 클래스에서 직접 구현 implement => Comparable()
		list.stream().sorted().forEach(n -> System.out.println(n));
		

	}

}

class Student implements Comparable<Student>{
	private String name;
	private int score;
	
	public Student() {}
	
	public Student(String name, int score) {
		this.name = name;
		this.score = score;
	}
	
	@Override
	public int compareTo(Student o) {
		// 점수기준 내림차순
		return o.getScore() - this.score;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", score=" + score + "]";
	}



	
}
