import java.io.*;
class Demo
{
    public static void main(String args[])
  {
      try
    {
	FileInputStream f=new FileInputStream("abc.txt");
	FileOutputStream f1=new FileOutputStream("hardik.txt");
	int ch;
	while((ch=f.read())!=-1)
       {
		f1.write(ch);
       }
	System.out.print("Data Inserted Successfully");
    }
    catch(Exception e)
    {
	System.out.println("File Not Found="+e);
    }
  }
}  