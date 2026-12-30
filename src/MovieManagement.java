import java.sql.*;
import java.util.Scanner;
class MovieManagement 
{
   
    String userName;
    String pass;
    String movie;
    String dir;
    String genre;
    String lang;
    String date;
    int id;
    Scanner sc;
    public MovieManagement(Scanner sc)
    {
        this.sc = sc;
    }
    MovieDAO obj = new MovieDAO();

    public boolean LoginAdmin() throws SQLException
    {
        System.out.println("==========Admin Login==========");
        System.out.print("Enter username:- ");
        userName = sc.next();
        System.out.print("Enter password:- ");
        pass = sc.next();
        
        return obj.LoginAdmin(userName, pass);
    }

    public void movieAdd() throws SQLException
    {
        System.out.println("==========Add Movie==========");
        System.out.print("Enter movie name:-");
        movie = sc.nextLine();
        
        System.out.print("Enter director name:-");
        dir=sc.nextLine();
        
        System.out.print("Enter genre:- ");
        genre = sc.nextLine();
        
        System.out.print("Enter movie languages:- ");
        lang = sc.nextLine();
        
        
        System.out.print("Enter release date(yyyy-MM-dd):- ");
        date= sc.nextLine();   
        
        System.out.println("Movie: [" + movie + "]");
System.out.println("Director: [" + dir + "]");
System.out.println("Genre: [" + genre + "]");
System.out.println("Language: [" + lang + "]");
System.out.println("Date: [" + date + "]");
        

        obj.addMovie(movie,dir,genre,lang,date);
    }

    public void disMov() throws SQLException
    {
        System.out.println("==========Movie Catalogue==========");
        System.out.println();
        obj.disMov();
    }

    public void updateMovie() throws SQLException
    {
        int choice;
        String WUpdate;
        String update;
        
       System.out.println("==========Update Movie Details=========="); 
       System.out.print("Enter movie id:-");
       id = sc.nextInt();
       System.out.println("1.Movie name");
       System.out.println("2.Director name");
       System.out.println("3.Genre");
       System.out.println("4.Languages");
       System.out.println("5.Release Date");
       System.out.print("Enter your choice:- ");
       choice = sc.nextInt();
       sc.nextLine();

       switch (choice) 
       {
        case 1:
            System.out.print("Enter movie name:-");
            update = sc.nextLine();
            WUpdate="movie_name";
            obj.updateMovie(WUpdate, update, id);
            break;

        case 2:
            System.out.print("Enter director's name:-");
            update = sc.nextLine();
            WUpdate="director_name";
            obj.updateMovie(WUpdate, update, id);
            break;

        case 3:
            System.out.print("Enter genre:-");
            update = sc.nextLine();
            WUpdate="genre";
            obj.updateMovie(WUpdate, update, id);
            break;

        case 4:
            System.out.print("Enter languages:-");
            update = sc.nextLine();
            WUpdate="language";
            obj.updateMovie(WUpdate, update, id);
            break;

        case 5:
            System.out.print("Enter release date(yyyy-MM-dd):-");
            update = sc.nextLine();
            WUpdate="release_date";
            obj.updateMovie(WUpdate, update, id);
            break;
       
        default:
            System.out.println("INVALID MOVIE_ID");
            break;
       }
    }

    public void SearchMov() throws SQLException
    {
        System.out.println("==========Search Movie==========");
        System.out.print("Enter movie name:-");
        movie = sc.nextLine();
        System.out.println();
        obj.Search(movie);
    }

    public void DeleteMov() throws SQLException
    {
        System.out.println("==========Delete Movie==========");
        System.out.print("Enter movie id:-");
        id = sc.nextInt();
        obj.DeleteMov(id);
    }
}