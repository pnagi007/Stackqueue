package Task;
import java.util.*;
public class Food_Order {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		
        String a = "Menus:" ;
        String b = "1.Tea" ;
        String c = "2.Coffee" ;
        String d = "3.Juice" ;
        String f = "4.Bill" ;
        String h = "5.Repeat Menu";
        String g = "6.Exit" ;
        String e = "What do you want?" ;
        System.out.println(a + "\n" + b + "\n" + c + "\n" + d + "\n" + f + "\n" + h + "\n" +g + "\n" +  e );
        int n=scan.nextInt();
        switch(n)
        {
        case 1:
        	System.out.println("Here is your tea.");
        	break;
        case 2:
        	System.out.println("Here is your coffee.");
        	break;
        case 3:
        	System.out.println("What juice do you want?");
        	System.out.println("Lime or Watermelon...");
        	break;
        case 4:
        	System.out.println("Here is your bill.");
        	 break;
        case 5:
        	System.out.println("Can I repeat menu once more?");
        	String ans=scan.nextLine();
            scan.nextLine();
            ans.equalsIgnoreCase("y");
    			System.out.println(a + "\n" + b + "\n" + c + "\n" + d + "\n" + f + "\n" + h + "\n" + g + "\n" + e);
        	break;
        case 6:
        	System.out.println("Thank you visit again.");
        	break;
        }
      	int v=scan.nextInt();
      	if(n==3)
      	{
        if(v==1)
     	{
    		System.out.println("Here is your lime.");
    	    }
     	else
    	    {
    		System.out.println("Here is your watermelon.");
    	    }}
      	
      	
        
        
        
        
     
        
	}

}
