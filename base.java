class Base
{
     void accept()
     {
         System.out.println("Base Class");
     }
}
class Derived extends Base
{
     void show()
     {
         System.out.println("Derived Class");
     }
   public static void main(String args[])
    {
         Derived d=new Derived();
         d.accept();
         d.show();
    }
}