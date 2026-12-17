/* Hotel Room Booking

Store:

Room Number
Room Type
Price
Booking Status

Display only available rooms.   
 If user input Booking staus as 0 or 1 then it checks the availability....
 */


import java.util.*;
class Hotel
{
    int rno,status;
    String rtype;
     float price;
    Scanner sc=new Scanner(System.in);
    void accept()
    {
         System.out.print("Enter Room Number :");
         rno=sc.nextInt();
         System.out.print("Enter Room Type :");
         rtype=sc.next();
         System.out.print("Enter Room's Price :");
         price=sc.nextFloat();
         System.out.print("Enter Room's Booking Status :");
         status=sc.nextInt();       
    }
   void disp()
    { 
          System.out.printf("%d number Room is Available\n",rno);
    }
   public static void main(String args[])
    {
          Scanner sc=new Scanner(System.in);
          System.out.print("Enter Limit :");
          int n=sc.nextInt();
          Hotel ob[]=new Hotel[n];
	  int i;
          for(i=0;i<n;i++)
	  {
               ob[i]=new Hotel();
               ob[i].accept();
         }
        for(i=0;i<n;i++)
        {
              if(ob[i].status==1)
              ob[i].disp();
         }
    }
}