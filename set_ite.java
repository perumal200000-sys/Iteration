package Iteration;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class set_ite {

	public static void main(String[] args) {
	
		Set<Integer> sc = new HashSet<>();
		
		sc.add(10);
		sc.add(20);
		sc.add(30);
		sc.add(40);
		
		Iterator<Integer> it = sc.iterator();
		
		while(it.hasNext()){
			int value = it.next();
			System.out.println(value);
		}
		

	}

}
