package com.linkcode.treeset;

import java.time.LocalDateTime;
import java.util.TreeSet;

public class MeetingSheduler {
	static TreeSet<LocalDateTime> meetings =new TreeSet<LocalDateTime>();
	
	public static void main(String[] args) {
		sheduleMeeting(LocalDateTime.of(2026,4,14,11,30));
		sheduleMeeting(LocalDateTime.of(2026,4,14,8,30));
		sheduleMeeting(LocalDateTime.of(2026,4,15,9,30));
		sheduleMeeting(LocalDateTime.of(2026,4,14,7,0));
		sheduleMeeting(LocalDateTime.of(2026,4,15,7,15));
		
		viewMeeting();
		
		System.out.println("First Meeting: ");
		System.out.println(meetings.getFirst());
		System.out.println("Last Meeting: ");
		System.out.println(meetings.getLast());
		System.out.println("Meeting from :"+LocalDateTime.of(2026,4,15,6,30));
		System.out.println(meetings.tailSet(LocalDateTime.of(2026,4,15,6,30)));
		
		
		
	}

	private static void viewMeeting() {
		meetings.forEach(val->System.out.println(val));
		
		
	}

	private static void sheduleMeeting(LocalDateTime time) {
		meetings.add(time);
		System.out.println("Meeting marked");
		
		
	}
}
