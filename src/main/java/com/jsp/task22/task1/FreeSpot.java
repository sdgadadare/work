package com.jsp.task22.task1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FreeSpot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> occupied= Arrays.asList(1,3,3,5);
		List<Integer> ans = freeSpots(occupied.size(), occupied);
		
		System.out.println(ans);
	}
	public static List<Integer> freeSpots(int capacity,List<Integer> occupied){
		ArrayList<Integer> ans = new ArrayList<Integer>();
		if( capacity<=0) {
		return ans;
		}
		boolean isOccupied[]=new boolean[capacity+1];
		
		for (int spot : occupied) {
	        if (spot >= 1 && spot <= capacity) {
	            isOccupied[spot] = true;
	        }
	    }
		
		for(int i=1;i<=capacity;i++) {
			if(!isOccupied[i])ans.add(i);
		}
		
		
		
		return ans;
	}

}
