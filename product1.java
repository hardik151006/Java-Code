import java.util.Scanner;
class Product
{
              int p_id;
              String pname;
              float price;  
              Scanner sc=new Scanner(System.in);
        void accept()
              {
              System.out.print("Enter product id:");
              p_id=sc.nextInt();
              System.out.print("Enter product name:");
              pname=sc.next();
              System.out.print("Enter product price:");
              price=sc.nextFloat();
              }
        void disp()
               {
                    System.out.println("Product ID="+p_id);
                    System.out.println("Product Name="+pname);
                    System.out.println("Product Price="+price);
               }
         public static void main(String args[])
             {
		int i,ch;
               Scanner sc=new Scanner(System.in);
		System.out.print("Enter Limit  :");
                int n=sc.nextInt();
               Product ob[]=new Product[n];
		for(i=0;i<n;i++)
		{
			ob[i]=new Product();
			ob[i].accept();
		}
             do
              {
              System.out.printf("1.Display all product info \n 2.search product by ID");
              System.out.print("Enter choice:");
              ch=sc.nextInt();
              switch(ch)
              {
                   case 1:
                                 System.out.print("Display all information:");
				 for(i=0;i<n;i++)
				  {
                                    ob[i].disp();
				  }
                                 break;
                  case 2:
                              System.out.print("Enter id to search:");
                              int id=sc.nextInt();
                              for(i=0;i<n;i++)
                               {
                                 if(ob[i].p_id==id)
                                      {
                                         break;
                                     }
                               }
                             if(i!=n)
                                System.out.print("Product is found");
                             else
                                System.out.print("Product is not found");
                           }
             
         } while(ch<3);
                        
      }      
}