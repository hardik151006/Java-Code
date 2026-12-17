/*  Complete Blood Donation Camp Management System (Mini Project)

Create a menu-driven program using an array of objects.

Menu:
Display All Donors
Search Donor by ID
Search by Blood Group
Display Eligible Donors   */


import java.util.Scanner;
class Donor
{
    int id,age,total_donors;
    String name,blood_grp;
    Scanner sc=new Scanner(System.in);
    void accept()
     {
        System.out.print("Enter Donor ID :");
        id=sc.nextInt();
        System.out.print("Enter Name of Donor :");
        name=sc.next();
        System.out.print("Enter Age of Donor :");
        age=sc.nextInt();
        System.out.print("Enter Blood Group of Donor  :");
        blood_grp=sc.next();      
     }
   void disp()
    {
        System.out.println("====================================");
        System.out.println("ID Of Donor="+id);
        System.out.println("Name Of Donor="+name);
        System.out.println("Age Of Donor="+age);
        System.out.println("Blood Group Of Donor="+blood_grp);
        System.out.println("====================================");
    }
  public static void main(String args[])
   {
        Scanner sc=new Scanner(System.in);
        int n,ch,i,id,bg;
        System.out.print("Enter Number of Donors (limit)  :");
        n=sc.nextInt();
        Donor ob[]=new Donor[n];
        for(i=0;i<n;i++)
        {
             ob[i]=new Donor();
             ob[i].accept();
        }
       do
       {
         System.out.printf("\n\n1-Display All\n2-Search Donor By ID\n3-Display Eligible Donor\n");
         System.out.print("Enter Choice  :");
         ch=sc.nextInt();
         switch(ch)
          {
              case 1: for(i=0;i<n;i++)
                             { 
                                 ob[i].disp();
                             }
                             break;
              case 2: System.out.print("Enter ID to Search Donor:");
                            id=sc.nextInt();
			    for(i=0;i<n;i++)
                             { 
                                 if(id==ob[i].id)
                                 break;
                             }
                              if(i!=n)
                              System.out.println("Record Found!!");
                              else
                              System.out.println("Record NOT Found!!");
                             break;
              case 3: for(i=0;i<n;i++)
                             { 
                                 if(ob[i].age>=18)
                                 System.out.printf("\n%s is Eligible Donor",ob[i].name);
                             }
                             break;
              default: System.out.println("Invalid Choice....");
          }
       }while(ch<4);
   }
}