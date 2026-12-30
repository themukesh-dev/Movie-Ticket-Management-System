import java.sql.*;
import java.util.Scanner;
class ScreenManagement 
{
   Scanner sc = new Scanner(System.in);
   TheatreDAO obj = new TheatreDAO();
   ScreenDAO obc = new ScreenDAO();
   int id;
   int snum;
   int scap;
   String sname;
   
   public void DisThea() throws SQLException
   {
      System.out.println("==========Available Theatres==========");
      obj.ViewThea();
      System.out.println();
      System.out.print("Enter Theatre Id:- ");
      id = sc.nextInt();
      System.out.println();
   }

   public void AddScreen() throws SQLException
   {
      DisThea();
      System.out.println("==========Add Screen==========");
      System.out.print("Enter screen number:-");
      snum = sc.nextInt();
      sc.nextLine();
      System.out.print("Enter screen name:- ");
      sname = sc.nextLine();
      System.out.print("Enter total seating capacity:-");
      scap = sc.nextInt();
      obc.AddScreen(id, snum, sname, scap);

   
   }

   public void ViewScreen() throws SQLException
   {
      DisThea();
      System.out.println("==========Available Screens==========");
      obc.ViewScreen(id);

   }

   public void UpdateScreen() throws SQLException
   {
      String scr;
      String scrV;
      int choice;
      DisThea();
      System.out.println("==========Update Screen Details==========");
      System.out.println("1.Update Screen Name");
      System.out.println("2.Update Screen Number");
      System.out.println("3.Update Seating Capacity");
      System.out.print("Enter your choice:- ");
      choice = sc.nextInt();
      sc.nextLine();

      switch (choice) 
      {
         case 1:
            System.out.print("Enter screen name:- ");
            scrV = sc.next();
            scr="screen_name";
            obc.UpdateScreen(id, scr, scrV);

            break;

         case 2:
            System.out.print("Enter screen number:- ");
            scrV = sc.next();
            scr="screen_number";
            obc.UpdateScreen(id, scr, scrV);
            break;

         case 3:
            System.out.print("Enter seating capacity:- ");
            scrV = sc.next();
            scr="total_seats";
            obc.UpdateScreen(id, scr, scrV);
            break;
      
         default:
            System.out.println("INVALID CHOICE");
            break;
      }
   }

   public void DelScr() throws SQLException
   {
      DisThea();
      System.out.println("==========Delete Screen==========");
      System.out.print("Enter Screen Number:- ");
      snum = sc.nextInt();
      obc.DelScr(id, snum);

   }
}
