package First;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class TimeDate {
	
	public static void main(String[] args) {
		
		//To print only the date
		LocalDate date = LocalDate.now();
		System.out.println(date);
		
		
		//to print only the time
		LocalTime time = LocalTime.now();
		System.out.println(time);
		
		
		//To print both the date & time
		LocalDateTime datetime = LocalDateTime.now();
		System.out.println(datetime);
		
		//To print individually
		System.out.println(datetime.getDayOfMonth());
		System.out.println(datetime.getDayOfYear());
		System.out.println(datetime.getHour());
		System.out.println(datetime.getMinute());
		System.out.println(datetime.getSecond());
		System.out.println(datetime.getMonthValue());
		System.out.println(datetime.getDayOfWeek());
		System.out.println(datetime.getMonth());
		
		
	}

}
