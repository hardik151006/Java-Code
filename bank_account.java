import java.util.Scanner;
class Bank
{
    Scanner sc=new Scanner(System.in);
    long acc_no;
    String acc_name;
    double bal;
    void create()
     {
          System.out.print("Enter Account Number:");
          acc_no=sc.nextLong();
          System.out.print("Enter Account Holder Name:");
          acc_name=sc.next();
          System.out.print("Enter YOur Balance:");
          bal=sc.nextDouble();
     }
    void deposit()
      {
           System.out.print("Enter Deposit Amount:");
          double depo=sc.nextDouble();
          double updated_bal=bal+depo;
          System.out.println("Updated Balance="+updated_bal);
      }
    void withdraw()
     {
           System.out.print("Enter Withdrawal Amount:");
	   double withdrawl=sc.nextDouble();
           if(withdrawl<=bal)
           {
                bal=bal-withdrawl;
                System.out.println("Withdrawal Successful");
                System.out.println("Remaining Balance="+bal);
           }
          else
           System.out.println("You have Insufficient Balance.....");
     }
     void checkbal()
     {
           System.out.println("Current balance="+bal);
     }
    public static void main(String args[])
     {
          int ch;
          Bank ob=new Bank();
          Scanner sc=new Scanner(System.in);
           ob.create();
           System.out.println("..........Account Created Successfully..........");
         do
          {
           System.out.println("1-Deposit");
           System.out.println("2-Withdrawal");
           System.out.println("3-Check Balance");
           System.out.println("4-Exit");
           System.out.println("Enter Command:");
          ch=sc.nextInt();
          switch(ch)
           {
                  case 1:ob.deposit();
                                break;
                  case 2:ob.withdraw();
                                break;
                  case 3:ob.checkbal();
                                break;
                  case 4:System.out.println("Thank You For Connecting Us!!");
                                break;
                  default:System.out.println("Invalid Choice");
           }
        }while(ch<5);
     }
}