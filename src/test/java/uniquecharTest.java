import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import org.testng.annotations.Test;

public class uniquecharTest {
  @Test
  public void f() {
	  String s1= "minnu";
	 
	  
	  Set<Character> uniquechar= new HashSet<Character>();
	  
	  
	  
	  
	  
	
	  
	   for(char ch: s1.toCharArray())
	  {
		  uniquechar.add(ch);
		  
	  }
	  System.out.print(uniquechar);
		  
	  
	  }
}
