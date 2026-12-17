import java.util.Scanner;
class Book
{
    int id,qty;
    String bname,author;
    float price;
    Scanner sc=new Scanner(System.in);
    void accept()
    {
        System.out.print("Enter Book ID :");
        id=sc.nextInt();
        System.out.print("Enter Book Name :");
        bname=sc.next();
        System.out.print("Enter Book Author Name :");
        author=sc.next();
        System.out.print("Enter Book Price :");
        price=sc.nextFloat();
        System.out.print("Enter Book Quantity :");
        qty=sc.nextInt();
    }
   void disp()
    {
        System.out.println("Book ID="+id);
        System.out.println("Book Name="+bname);
        System.out.println("Book Author Name="+author);
        System.out.println("Book Price="+price);
        System.out.println("Book Quantity="+qty);
    }
   void quantity()
    {
       System.out.printf("%s Book's Quantity=%d",bname,qty);
    }
   public static void main(String args[])
    {
         Scanner sc=new Scanner(System.in);
         System.out.print("Enter Limit:");
         int n=sc.nextInt();
         Book ob[]=new Book[n];
         int i;
         for(i=0;i<n;i++) 
         {
               ob[i]=new Book();
               ob[i].accept();
          }
         System.out.print("Enter Book's ID To Search a Book's Quantity :");
         int s=sc.nextInt();
        for(i=0;i<n;i++)
        {
             if(ob[i].id== s)
                {
	            /* System.out.println(ob[i].qty);*/
			ob[i].quantity();
                }
        }
    }
}