package day14;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;

public class Date01 {

	public static void main(String[] args) {
		// 날짜 글래스
		// Date 클래스 => Deprecated(비권장)
		// Calendar 클래스 / LocalDate 클래스
		
		Date d = new Date();
		System.out.println(d);  //오늘 날짜
		System.out.println(d.getDate()); //나오기는함
		
		Calendar c = Calendar.getInstance();  //추상클래스 new 객체 생성 불가능
		int year = c.get(Calendar.YEAR); // 멤버변수 static final
		System.out.println(year);
		int month = c.get(Calendar.MONTH);
		System.out.println(month+1); // 0~11월
		int day = c.get(Calendar.DAY_OF_MONTH);
		System.out.println(day);
		
		System.out.println(year+"-"+(month+1)+"-"+day);
		
		System.out.println("-----------------");
		LocalDate date = LocalDate.now();  // 오늘날짜 리턴
		System.out.println(date);
		
		LocalDateTime datetime = LocalDateTime.now();
		System.out.println(datetime);
		System.out.println(datetime.getYear());
		System.out.println(datetime.getMonth()); // NOVEMBER
		System.out.println(datetime.getMonthValue()); // 11
		System.out.println(datetime.getDayOfMonth()); // 23
		System.out.println(datetime.toLocalDate());
		
		LocalDateTime birth = LocalDateTime.of(2009, 9, 30, 8, 30);
		System.out.println(birth);
		
		// formarrer y M d g m s
		DateTimeFormatter df= DateTimeFormatter
				.ofPattern("yyyy/MM/dd hh:mm:ss");
		System.out.println(df.format(birth));
		long days = ChronoUnit.DAYS.between(datetime, birth); // 일차이
		System.out.println(days);
		long months = ChronoUnit.MONTHS.between(datetime, birth); //개월차이
		
		Duration.between(datetime, birth);
		
		Period.between(date, date); //두 시간사이 간격
	}
	

}
