package practicedatadriventesting;

import java.util.Random;

//for banking application
public class Genarate_AlphaNumeric_RandomNumber {

	public static void main(String[] args) 
	{
		
		
	  Random random=new Random();
	  int randomInt=random.nextInt(1000);
	  System.out.println(randomInt);
	  
      int n=20;
      // choose a Character random from this String
      String AlphaNumericString="ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxz";
      
      //create StringBuffer size of AlphaNumericString
      StringBuilder sb=new StringBuilder(n);
      
      for (int i = 0; i < n; i++) 
      {
		//generate a random number between 0 to AlhpaNumericString variable length
    	  int index=(int)(AlphaNumericString.length()*Math.random());
    	  
        //add Character one by one in end of sb
    	  sb.append(AlphaNumericString.charAt(index));
	}
      System.out.println(sb);
	}

}
