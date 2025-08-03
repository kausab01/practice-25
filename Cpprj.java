import java.util.Scanner;

public class Cpprj {
	static void menu()
	{
		
		System.out.println("MENU:");
		System.out.println("1. ADMIN PORTAL");
		System.out.println("2. TEACHER PORTAL");
		System.out.println("3. STUDENT PORTAL");
		System.out.println("4. RESULT PORTAL");
	}
	
	static void admin()
	{
		  System.out.println("<Admin Portal>");
    	  System.out.println("<Teacher Account>");
    	  System.out.println("1. ADD");
    	  System.out.println("2. UPDATE");
    	  System.out.println("3. DELETE");
    	  System.out.println("4. SHOW");
    	  System.out.println("5. SALARY");
    	  System.out.println("6 SHOW All teacher");
    	  System.out.println("0. BACK MENU");
	}
	static void student()
	{
		  System.out.println("<STUDENT PORTAL>");
		  System.out.println("1. ADD");
    	  System.out.println("2. UPDATE");
    	  System.out.println("3. DELETE");
    	  System.out.println("4. SHOW");
    	  System.out.println("0. BACK MENU");
	}
	
	public static void main(String[] args) 
	{
		
		Scanner a= new Scanner(System.in);
		String id,name,uid,usub,ustd,uname,upass,uclss;
		int i=0,m=0,b=0,v=0,l=50,j=0,ns=1,d=0,c=0,e,f,g,ac=1,st=0;
		int v2,v3,v4;
		int r1=1,np1=0 ,np2=0,P1=0,P2=0;
		int P4 = 0,P3=0,OP1=0,OP2=0,OP3=0,OP4=0;
		int t1=0;
	    double total=0;
		School k[]= new School[l];
		School A[]= new School[l];
		School s[]= new School[l];
		School R[]= new School[l];
		Teacher T[]= new Teacher[l];
		System.out.println("WELCOME BACK TO SCHOOL");
		boolean p=true,q=true,o=true,a1=true,a0=true,R1=true,M=true;
		while(p)
		{
			a0=true;
			menu();
		    System.out.print("choice :");
		    int ch=Integer.parseInt(a.nextLine());
           switch(ch)
           {
           case 1:
        	   System.out.println("<Admin Portal>");
        	   System.out.println("1. REGISTRATION");
        	   System.out.println("2. LOGIN");
       		   System.out.println("0. BACK MENU");
       		   System.out.print("choice :");
 		       ch=Integer.parseInt(a.nextLine());
 		      switch(ch)
 	            {
/*REGISTRATION*/ 	 case 1:
 	        	  
 	        	           //0
 	                	   k[i]= new School();
 	                       k[i].account();
 	                       i++;
 	                     break;
 /*LOGIN*/	                case 2:
	                       
 	        	            System.out.println("<LOGIN>");
 	        	            System.out.print("USERNAME :");
 	        	            String unm=a.nextLine();
 	        	            System.out.print("PASSWORD :");
 	        	            String pass=a.nextLine();
 	        	        for(j=0;j<i;j++)   //1<0 0<=0
 	                      {
 	        		    if(k[j].uname.equals(unm) && k[j].pass.equals(pass))
 	        		      {
 	        			     System.out.println("login successfully...");
 	        			   while(a0){
 	        				   q=true;
 	        				   a1=true;
 	        				   R1=true;
 	        			     System.out.println(">>WELCOME ADMIN!");
	        			     System.out.println("\n<Admin Portal>");
	        			     System.out.println("1. Teacher Account");
	        			     System.out.println("2. Student Account");
	        			     System.out.println("3. Result");
	        			     System.out.println("0. EXIT");
	        			     
	        			     System.out.print("choice :");
	        	 		      ch=Integer.parseInt(a.nextLine());
	        			    switch(ch)
	        			          {
/*TEACHER PORTAL*/	            case 1:
	        			        	  while(q)
	        			        	  {
	        			        	  admin();
	        			        	  System.out.print ("choice :");
	    	        	 		      ch=Integer.parseInt(a.nextLine());
	        			        	     switch(ch)
	        			        	     {
	        			        	     case 1:
	        			        	    	 System.out.println("|ADD|");
	        			        	    	
	        			        	    	 A[d]=new School();
	        			        	    	 A[d].taccount();	       
	        			        	    	 d++;
	        			        	    	 m+=ns;
	   	        			        	  break;
	        			        	     case 2:
	        			        	    	 System.out.println("enter id : ");
	        			        	    	 id=a.nextLine();
	        			        	    	 for(b=0;b<m;b++)
	        			        	    	 {
	        			        	    	  if(A[b].tid.equals(id))
	        			        	    		 {
	        			        	    	 System.out.println("|UPDATE|");
	        			        	    	 System.out.println("1. EMP-ID ");
	        			        	    	 System.out.println("2. NAME ");
	        			        	    	 System.out.println("3. SUBJECT ");
	        			        	    	 System.out.println("4. STUDENT ");
	        			        	    	 System.out.print("choice :");
	   	    	        	 		         ch=Integer.parseInt(a.nextLine());
	   	    	        	 		            switch(ch)
	   	    	        	 		               {
	   	    	        	 		                 case 1:
	   	    	        	 		                 {
	   	    	        	 		                   System.out.println("update : EMP-ID ");
	   	    	        	 		                   System.out.print("current id = "+A[b].tid+"\nEnter new id : ");
	   	    	        	 		                   id=a.nextLine();
	   	    	        	 		                   A[b].tid=id;
	   	    	        	 		                   System.out.println("Id updated..!!");
	   	    	        	 		                 }
	  	   	        			        	           break;
	  	        			        	             case 2:
	  	        			        	             {
	  	        			        	               System.out.println("update : NAME ");
		   	    	        	 		               System.out.print("current name = "+A[b].name+"\nEnter new name : ");
		   	    	        	 		               name=a.nextLine();
		   	    	        	 		               A[b].name=name;
		   	    	        	 		               System.out.println("NEW NAME : "+A[b].name);
		   	    	        	 		               System.out.println("Name updated..!!");
	  	        			        	             }     
	  	   	        			        	           break;
	  	   	        			        	         case 3:
	  	   	        			        	         {
	  	   	        			        	           System.out.println("update : SUBJECT ");
	   	    	        	 		                   System.out.print("current subject = "+A[b].sub+"\nEnter new subject : ");
	   	    	        	 		                   usub=a.nextLine();
	   	    	        	 		                   A[b].sub=usub;
	   	    	        	 		                   System.out.println("sub Name updated..!!");
	  	   	        			        	         }
	  		   	        			                   break;
	 	        			        	             case 4:
	 	        			        	             {
	 	        			        	               System.out.println("update : STUDENT ");
		   	    	        	 		               System.out.print("current no of student = "+A[b].std+"\nEnter no : ");
		   	    	        	 		               ustd=a.nextLine();
		   	    	        	 		               A[b].std=ustd;
		   	    	        	 		               System.out.println("student updated..!!");
	 	        			        	             }
		   	    	        	 		               break;
	   	    	        	 		            }
	        			        	    	 }
	        			        	     }
	   	        			        	  break;
	        			        	     case 3:
	        			        	    	 System.out.println("DELETE");
	        			        	    	 System.out.print("enter id : ");
	        			        	    	 id=a.nextLine();
	        			        	    	 for(c=0;c<m;c++)
	        			        	    	 {
	        			        	    	  if(A[c].tid.equals(id))
	        			        	    		 {
	        			        	    		  System.out.println("EMP-ID : "+A[c].tid);
	        			        	    		  A[c].tid=" ";
	        			        	    		  A[c].name=" ";
	        			        	    		  A[c].std=" ";
	        			        	    		  A[c].sub=" ";
	        			        	    	
	        			        	    		 }
	        			        	    	  System.out.println("all record deleted..!!");
	        			        	    	 }
	   	        			        	  break;
	        			        	     case 4:
	        			        	    	 System.out.println("SHOW");
	        			        	    	 System.out.print("enter id : ");
	        			        	    	 id=a.nextLine();
	        			        	    	 for(e=0;e<m;e++)
	        			        	    	 {
	        			        	    		 if(A[e].tid.equals(id))
	        			        	    		 {
	        			        	    			    System.out.println("EMP ID : "+A[e].tid);
	        			        	    				System.out.println("NAME : "+A[e].name);
	        			        	    				System.out.println("SUBJECT : "+A[e].sub);
	        			        	    				System.out.println("STUDENT : "+A[e].std);
	        			        	    				System.out.println("SALARY : "+A[e].salary);
	        			        	    				System.out.println("_______________________________");
	        			        	    				
	        			        	    		 }
	        			        	    	 }
	   	        			        	  break;
	        			        	     case 5:
	        			        	    	 System.out.println("ENTER EMP ID : ");
	        			        	 		 id=a.nextLine();
	        			        	 		 for(g=0;g<m;g++)
	        			        	    	 {
	        			        	    		 if(A[g].tid.equals(id))
	        			        	    		 {
	        			        	 		      A[g].tsalary(); 
	        			        	    		 }
	        			        	    	 }
	   	        			        	  break;
	        			        	     case 6:
	        			        	    	 System.out.println("SHOW all teacher ");
	        			        	    	 System.out.println("\t| EMP ID|NAME\t|SUBJECT\t|STUDENT\t|SALARY\t|");
	        			        	    	 for(e=0;e<=m;e++)
	        			        	    	 {
	        			        	    		 System.out.println(A[e]);
	        			        	    	 }
	   	        			        	  break;
	        			        	     case 0:
	        			        	    	 q=false;
	   	        			        	  break;
	        			        	     }
	        			        	    }
	        			      
	        			          
	        			        	  break;
	 /*STUDENT PORTAL*/        case 2:
		                            while(a1)
		                            {
	        			            student();
	        				    	     System.out.print("choice :");
	    	        	 		         ch=Integer.parseInt(a.nextLine()); 
	    	        	 		         switch(ch)
	    	        	 		         {
	    	        	 		           case 1:
	    	        	 		        	     s[v]=new School();
	    	        	 		        		 s[v].student();  
	    	        	 		        	     v++;
	    	        	 		        	     st+=v;
	    	        	 		        	  break;
	    	        	 		           case 2:
	    	        	 		        	  System.out.println("|UPDATE|");
	    	        	 		        	  System.out.print("enter id : ");
		        			        	      id=a.nextLine();
		        			        	      for(v2=0;v2<st;v2++)
		        			        	    	 {
		        			        	    	  if(s[v2 ].sid.equals(id))
		        			        	    		 {
		        			        	    		  System.out.println("1 STUDENT ID\n2 NAME\n3 SURNAME\n4 FATHER NAME\n5 CLASS\n6 PASSWORD");
		        			        	    		  System.out.print("choice :");
		     	    	        	 		          ch=Integer.parseInt(a.nextLine());
		     	    	        	 		            switch(ch)
		     	    	        	 		            {
		     	    	        	 		            case 1:
		     	    	        	 		            	   System.out.println("STUDENT ID ");
			   	    	        	 		                   System.out.print("current id = "+s[v2].sid+"\nEnter new id : ");
			   	    	        	 		                   id=a.nextLine();
			   	    	        	 		                   s[v2].sid=id;
			   	    	        	 		                   System.out.println("Id updated..!!");
		     	    	        	 		            	break;
		     	    	        	 		            case 2:
		     	    	        	 		                   System.out.println("NAME");
		   	    	        	 		                       System.out.print("current NAME = "+s[v2].name+"\nEnter new NAME : ");
		   	    	        	 		                       uname=a.nextLine();
		   	    	        	 		                       s[v2].name=uname;
		   	    	        	 		                       System.out.println("NAME updated..!!");
		     	    	        	 		            	break;
		     	    	        	 		            case 3:
			     	    	        	 		               System.out.println("SURNAME");
			   	    	        	 		                   System.out.print("current SURNAME = "+s[v2].sname+"\nEnter new NAME : ");
			   	    	        	 		                   uname=a.nextLine();
			   	    	        	 		                   s[v2].sname=uname;
			   	    	        	 		                   System.out.println("SURNAME updated..!!");
	     	    	        	 		            	    break;
		     	    	        	 		            case 4:
		     	    	        	 		                   System.out.println("FATHER NAME");
		   	    	        	 		                       System.out.print("current NAME = "+s[v2].fname+"\nEnter new NAME : ");
		   	    	        	 		                       uname=a.nextLine();
		   	    	        	 		                       s[v2].fname=uname;
		   	    	        	 		                       System.out.println("FATHER NAME updated..!!");
	     	    	        	 		            	    break;
		     	    	        	 		            case 5:
		     	    	        	 		            	   System.out.println("CLASS");
		   	    	        	 		                       System.out.print("current CLASS = "+s[v2].clss+"\nEnter new CLASS : ");
		   	    	        	 		                       uclss=a.nextLine();
		   	    	        	 		                       s[v2].clss=uclss;
		   	    	        	 		                       System.out.println("CLASS updated..!!");
     	    	        	 		            	        break;
		     	    	        	 		            case 6:
		     	    	        	 		                   System.out.println("PASSWORD");
		   	    	        	 		                       System.out.print("current PASSWORD = "+s[v2].spass+"\nEnter new PASSWORD : ");
		   	    	        	 		                       upass=a.nextLine();
		   	    	        	 		                       s[v2].spass=upass;
		   	    	        	 		                       System.out.println("PASSWORD updated..!!");
   	    	        	 		                        	break;
		     	    	        	 		            }
		        			        	    		 }
		        			        	    	 }
		        			        	      break;
	    	        	 		           case 3:
	    	        	 		        	   System.out.println("|DELETE|");
	    	        	 		          	  System.out.print("enter id : ");
		        			        	      id=a.nextLine();
		        			        	      for(v3=0;v3<st;v3++)
		        			        	    	 {
		        			        	    	  if(s[v3].sid.equals(id))
		        			        	    		 {
		        			        	    		  s[v3].sid=" ";
		        			        	    		  s[v3].name="";
		        			        	    		  s[v3].fname="";
		        			        	    		  s[v3].sname="";
		        			        	    		  s[v3].clss=" ";
		        			        	    		  s[v3].spass=" ";
		        			        	    		 }
		        			        	    	  System.out.println("all record deleted..!!");
		        			        	    	 }
	    	        	 		        	  break;
	    	        	 		           case 4:
	    	        	 		        	            System.out.println("|SHOW|");
	    	        	 		        	            System.out.print("enter id : ");
		        			        	                id=a.nextLine();
		        			        	      for(v4=0;v4<st;v4++)
		        			        	    	 {
		        			        	    	  if(s[v4].sid.equals(id))
		        			        	    		 {
		        			        	    		    System.out.println("_______________________________");
		        			        	    		    System.out.println("STUDENT ID : "+s[v4].sid);
	        			        	    				System.out.println("NAME : "+s[v4].name);
	        			        	    				System.out.println("SURNAME : "+s[v4].sname);
	        			        	    				System.out.println("FATHER NAME : "+s[v4].fname);
	        			        	    				System.out.println("CLASS : "+s[v4].clss);
	        			        	    				System.out.println("PASSWORD: "+s[v4].spass);
	        			        	    				System.out.println("_______________________________");
		        			        	    		 }
		        			        	    	  
		        			        	    	 }
	    	        	 		        	  break;
	    	        	 		           case 0:
	    	        	 		        	   a1=false;
	    	        	 		        	  break;
	    	        	 		         }
		                            }
	        			        	  break;
	/*RESULT PORTAL*/        	case 3:
	        			        	  System.out.println("<RESULT PORTAL>");
	        			        	  while(R1){
	        			        	  System.out.println("1. SEARCH\n2. SHOW\n3. EDIT\n0. BACK MENU");
	        			        	  System.out.print("choice :");
	    	        	 		      ch=Integer.parseInt(a.nextLine());  
	    	        	 		      switch(ch) 
	    	        	 		      {
	    	        	 		      case 1:
	    	        	 		    	  // R[r1]=new School();
	    	        	 		    	   // r1=v;
	    	        	 		    	  System.out.println("ENTER Student ID :");
	    	        	 		    	  id=a.nextLine();
	    	        	 		    	for(int y=0;y<st-1;y++)
		    	        	 		      {
	    	        	 		    		
	    	        	 		    		 if(s[y].sid.equals(id))
	    	        	 		    		 {
		    	        	 		    	  System.out.println(" ************************RESULT **************************");
		    	        	 		    	  System.out.println("COLLEGE: Asterisc higher university, Nagpur");
		    	        	 		    	  System.out.print("NAME : "+(s[y].name+" "+s[y].sname));
	    	        	 		    	      System.out.println("\tFATHER NAME : "+(s[y].fname+" "+s[y].sname));
	    	        	 		    	      System.out.println("ROLL NUMBER: AST"+s[y].sid);
	    	        	 		    	      System.out.println("----------------------------------------------------------");
	    	        	 		    	      System.out.println("SUBJECTS\tINTERNAL\tON PAPER\tTOTAL");
	    	        	 		    	      System.out.println("----------------------------------------------------------");
	    	        	 		    	      System.out.print("MA-102");
	    	        	 		    	      System.out.print("\t\t"+s[y].p1);
	    	        	 		    	      System.out.print("\t\t"+s[y].p2);
	    	        	 		    	      int c1=(s[y].p1+s[y].p2);
	    	        	 		    	      s[y].result=c1;
	    	        	 		    	      System.out.println("\t\t"+s[y].result);
	    	        	 		    	      
	    	        	 		    	      System.out.print("EN-102");
	    	        	 		    	      System.out.print("\t\t"+s[y].I);
	    	        	 		    	      System.out.print("\t\t"+s[y].op1);
	    	        	 		    	      int c2=(s[y].I+s[y].op1);
	    	        	 		    	      s[y].result=c2;
	    	        	 		    	      System.out.println("\t\t"+s[y].result);
	    	        	 		    	      
	    	        	 		    	      System.out.print("CS-111");
	    	        	 		    	      System.out.print("\t\t"+s[y].I2);
	    	        	 		    	      System.out.print("\t\t"+s[y].op2);
	    	        	 		    	      int c3=(s[y].I2+s[y].op2);
	    	        	 		    	      s[y].result=c3;
	    	        	 		    	      System.out.println("\t\t"+s[y].result);
	    	        	 		    	      
	    	        	 		    	      System.out.print("HS-107");
	    	        	 		    	      System.out.print("\t\t"+s[y].I3);
	    	        	 		    	      System.out.print("\t\t"+s[y].op3);
	    	        	 		    	      int c4=(s[y].I3+s[y].op3);
	    	        	 		    	      s[y].result=c4;
	    	        	 		    	      System.out.println("\t\t"+s[y].result);
	    	        	 		    	      
	    	        	 		    	      System.out.print("MT-101");
	    	        	 		    	      System.out.print("\t\t"+s[y].I4);
	    	        	 		    	      System.out.print("\t\t"+s[y].op4);
	    	        	 		    	      int c5=(s[y].I4+s[y].op4);
	    	        	 		    	      s[y].result=c5;
	    	        	 		    	      System.out.println("\t\t"+s[y].result);
	    	        	 		    	      
	    	        	 		    	      System.out.println("----------------------------------------------------------");
	    	        	 		    	      s[y].result=(c1+c2+c3+c4+c5);
	    	        	 		    	      total+=s[y].result;
	    	        	 		    	      System.out.print("TOTAL MARKS: "+total);
	    	        	 		    	      if(total>300)
	    	        	 		    	      {
	    	        	 		    	      System.out.println("\tRESULT: PASS");
	    	        	 		    	      }
	    	        	 		    	      else{
	    	        	 		    	    	  System.out.println("\tRESULT: fail");
	    	        	 		    	      }
	    	        	 		    		 }
	    	        	 		    		 else
	    	        	 		    		 {
		    	        	 		    	  System.out.println("wrong");
	    	        	 		    		 }
	     			        	    		
		    	        	 		      }
	    	        	 		    	 break;
	    	        	 		      case 2:
	    	        	 		    	  System.out.println(" ************************RESULT **************************");
	    	        	 		    	  for(int r3=0;r3<st;r3++)
	    	        	 		    	  {
	    	        	 		    		 System.out.print("NAME : "+(s[r3].name+" "+s[r3].sname));
	    	        	 		    		 System.out.print("\t"+s[r3].result);
	    	        	 		    		 if(total>300)
	    	        	 		    	      {
	    	        	 		    	      System.out.println("\tRESULT: PASS");
	    	        	 		    	      }
	    	        	 		    	      else{
	    	        	 		    	    	  System.out.println("\tRESULT: fail");
	    	        	 		    	      }
	    	        	 		    		 
	    	        	 		    	  }
	    	        	 		    	  System.out.println("--------------------------------------------------------------");
	    	        	 		    	  break;
	    	        	 		      case 3:
	    	        	 		    	  System.out.println("ENTER Student ID :");
	    	        	 		       	  id=a.nextLine();
	    	        	 		     	for(int r2=0;r2<st;r2++)
		    	        	 		      {
	    	        	 		    		 if(s[r2].sid.equals(id))
	    	        	 		    		 {
	    	        	 		    			 while(M){
	    	        	 		    			System.out.println("SELECT SUBJECT:");
	    	        	 		    			System.out.println("1) MA-102");
	    	        	 		    			System.out.println("2) EN-102");
	    	        	 		    			System.out.println("3) CS-111");
	    	        	 		    			System.out.println("4) HS-107");
	    	        	 		    			System.out.println("5) MT-101");
	    	        	 		    			System.out.println("0) BACK");
	    	        	 		    			System.out.print("choice :");
	    	        	 		 		        ch=Integer.parseInt(a.nextLine());
	    	        	 		 		        switch(ch)
	    	        	 		 		        {
	    	        	 		 		        case 1:
	    	        	 		 		        	System.out.println("*MA-102*");
	    	        	 		 		        	System.out.println("Marks:\n1) Internal\n 2) On Paper  ");
	    	        	 		 		        	System.out.print("choice :");
		    	        	 		 		        ch=Integer.parseInt(a.nextLine());
		    	        	 		 		        switch(ch)
		    	        	 		 		        {
		    	        	 		 		           case 1:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].p1);
		    	        	 		 		        	System.out.println("New marks : "  );
		    	        	 		 		        	np1=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].p1=np1;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	 break;
		    	        	 		 		           case 2:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].p2);
		    	        	 		 		        	System.out.println("New marks : "+np2);
		    	        	 		 		        	np2=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].p2=np2;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	 break;
		    	        	 		 		        }
	    	        	 		 		        	break;
	    	        	 		 		        case 2:
	    	        	 		 		        	System.out.println("*EN-102*");
	    	        	 		 		        	System.out.println("Marks:\n1) Internal\n 2) On Paper  ");
	    	        	 		 		        	System.out.print("choice :");
		    	        	 		 		        ch=Integer.parseInt(a.nextLine());
		    	        	 		 		        switch(ch)
		    	        	 		 		        {
		    	        	 		 		          case 1:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].I);
		    	        	 		 		        	System.out.println("New marks : "+P1);
		    	        	 		 		        	P1=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].I=P1;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	break;
		    	        	 		 		          case 2:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].op1);
		    	        	 		 		        	System.out.println("New marks : "+OP1);
		    	        	 		 		        	OP1=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].op1=OP1;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	break;
		    	        	 		 		        }
	    	        	 		 		        	break;
	    	        	 		 		        case 3:
	    	        	 		 		        	System.out.println("*CS-111 *");
	    	        	 		 		        	System.out.println("Marks:\n1) Internal\n 2) On Paper  ");
	    	        	 		 		        	System.out.print("choice :");
		    	        	 		 		        ch=Integer.parseInt(a.nextLine());
		    	        	 		 		        switch(ch)
		    	        	 		 		        {
		    	        	 		 		          case 1:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].I2);
		    	        	 		 		        	System.out.println("New marks : "+P2);
		    	        	 		 		        	P2=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].I2=P2;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	break;
		    	        	 		 		          case 2:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].op2);
		    	        	 		 		        	System.out.println("New marks : "+OP2);
		    	        	 		 		        	OP2=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].op2=OP2;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	break;
		    	        	 		 		        }
    	        	 		 		            	break;
	    	        	 		 		        case 4:
	    	        	 		 		        	System.out.println("*HS-107*");
	    	        	 		 		        	System.out.println("Marks:\n1) Internal\n 2) On Paper  ");
	    	        	 		 		        	System.out.print("choice :");
		    	        	 		 		        ch=Integer.parseInt(a.nextLine());
		    	        	 		 		        switch(ch)
		    	        	 		 		        {
		    	        	 		 		          case 1:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].I3);
		    	        	 		 		        	System.out.println("New marks : "+P3);
		    	        	 		 		        	P3=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].I3=P3;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	break;
		    	        	 		 		          case 2:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].op3);
		    	        	 		 		        	System.out.println("New marks : "+OP3);
		    	        	 		 		        	OP3=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].op3=OP3;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	break;
		    	        	 		 		        }
  	        	 		 		                	break;
	    	        	 		 		        case 5:
	    	        	 		 		        	System.out.println("*MT-101*");
	    	        	 		 		        	System.out.println("Marks:\n1) Internal\n 2) On Paper  ");
	    	        	 		 		        	System.out.print("choice :");
		    	        	 		 		        ch=Integer.parseInt(a.nextLine());
		    	        	 		 		        switch(ch)
		    	        	 		 		        {
		    	        	 		 		          case 1:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].I4);
		    	        	 		 		        	System.out.println("New marks : "+P4);
		    	        	 		 		        	P4=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].I4=P4;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	break;
		    	        	 		 		          case 2:
		    	        	 		 		        	System.out.println("old marks : "+s[r2].op4);
		    	        	 		 		        	System.out.println("New marks : "+OP4);
		    	        	 		 		        	OP4=Integer.parseInt(a.nextLine());
		    	        	 		 		        	s[r2].op4=OP4;
		    	        	 		 		        	System.out.println("ok done...");
		    	        	 		 		        	break;
		    	        	 		 		        }
		    	        	 		 		        M=false;
	        	 		 		        	        break;
	    	        	 		 		        case 0:
	    	        	 		 		          M=false;
	    	        	 		 		        	break;
	    	        	 		 		        
	    	        	 		 		        }
	    	        	 		 		        }
	    	        	 		    		 }
		    	        	 		      }
	    	        	 		    	  break;
	    	        	 		      case 0:
	    	        	 		    	  R1=false;
	    	        	 		    	  break;
	    	        	 		      
		    	        	 	         
	    	        	 		      }
	        			        }
	        			        
	        			        	  break;
	/*ADMIN ID EXIT */   case 0:
		                   a0=false;
		                   System.out.println("ACCOUNT LOGOUT SUCCESSFULLY!");
		                   break;
	        			          }
 	        			    }
 	        		      }
 	        		      
 	        		      
 	        			     
 	        		      else if(!k[j].uname.equals(unm)){
 	        			     System.out.println("wrong username");
 	        		       }
 	        		      else
 	        		        {
 	        			     System.out.println("wrong pass");
 	        		        }
 	                      }
 	        	         break;
/*MAIN EXIT*/ 	  case 0:
 	                	  a0=false;
 	        	          System.out.println("EXIT");
 	        	         break;
 	                  }
 	        	      
       		   
        	   break;
           case 2:/*TEACHER PORTAL>>>*/
        	   T[i]= new Teacher();
        	   System.out.println("<TEACHER PORTAL>");
        	   System.out.println("1. LOGIN");
        	   System.out.println("2. REGISTRATION");
       		   System.out.println("0. BACK MENU");
       		   System.out.print("choice :");
 		       ch=Integer.parseInt(a.nextLine());
 		       switch(ch)
 		       {
 		       case 1:
 		    	   System.out.println("LOGIN");
 		    	   System.out.print("USERNAME :");
   	               String unm=a.nextLine();
   	               System.out.print("PASSWORD :");
   	               String pass=a.nextLine();
   	               for(int t2=0;t2<i;t2++)
   	               {
   	            	   if(T[j].Tpass.equals(pass))
   	            	   {
   	            		   System.out.println("hello");
   	            	   }
   	            	   
   	               }
 		    	   break;
 		       case 2:
 		    	   System.out.println("REGISTRATION>>");
 		    	  
 		    	   T[i].treg();
 		    	   i++;
 		    	   break;
		       case 0:
		    	   System.out.println("back");
		    	   break;
		    	    
 		       }
        	   break;
           case 3:
        	   System.out.println("<STUDENT PORTAL>");
        	   break;
           case 4:
        	   System.out.println("<RESULT PORTAL>");
        	   p=false;
        	   break;
           default :
        	   break;
           }
		
		}	
	}

}