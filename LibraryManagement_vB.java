import java.util.ArrayList;
import java.util.Scanner;


public class LibraryManagement_vB {


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        Library library = new Library();


        while (true) {


            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Student");
            System.out.println("3. View Books");
            System.out.println("4. View Students");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");

            System.out.print("Choose option: ");


            int choice;


            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch (Exception e) {

                System.out.println("Enter a valid number");
                continue;

            }




            switch (choice) {


                case 1:


                    System.out.print("Enter Book ID: ");
                    String bookId = sc.nextLine();


                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();


                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();


                    System.out.print("Enter Number of Copies: ");
                    int copies = Integer.parseInt(sc.nextLine());



                    try {

                        library.addBook(
                                new Book(bookId, title, author, copies)
                        );

                        System.out.println("Book added successfully");


                    } catch (Exception e) {

                        System.out.println("Error: " + e.getMessage());

                    }


                    break;






                case 2:


                    System.out.print("Enter Student ID: ");
                    String studentId = sc.nextLine();


                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();


                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();



                    try {


                        library.addStudent(
                                new Student(studentId, name, email)
                        );


                        System.out.println("Student added successfully");


                    } catch (Exception e) {


                        System.out.println("Error: " + e.getMessage());


                    }


                    break;







                case 3:

                    library.displayBooks();

                    break;







                case 4:

                    library.displayStudents();

                    break;







                case 5:


                    System.out.print("Enter Student ID: ");
                    studentId = sc.nextLine();


                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextLine();


                    library.borrowBook(studentId, bookId);


                    break;







                case 6:


                    System.out.print("Enter Student ID: ");
                    studentId = sc.nextLine();


                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextLine();


                    library.returnBook(studentId, bookId);


                    break;







                case 7:


                    System.out.println("Goodbye!");

                    return;






                default:

                    System.out.println("Invalid option");

            }

        }

    }

}





// ================= BOOK CLASS =================


class Book {


    private String bookId;

    private String title;

    private String author;

    private int totalCopies;

    private int availableCopies;





    public Book(String bookId, String title, String author, int copies) {


        if(bookId.isEmpty() || title.isEmpty() || author.isEmpty()) {

            throw new IllegalArgumentException("Fields cannot be empty");

        }


        if(copies <= 0){

            throw new IllegalArgumentException("Copies must be greater than zero");

        }



        this.bookId = bookId;

        this.title = title;

        this.author = author;

        this.totalCopies = copies;

        this.availableCopies = copies;

    }






    public String getBookId(){

        return bookId;

    }




    public String getTitle(){

        return title;

    }




    public boolean borrowBook(){


        if(availableCopies > 0){

            availableCopies--;

            return true;

        }


        return false;

    }





    public void returnBook(){


        if(availableCopies < totalCopies){

            availableCopies++;

        }

    }







    public void displayBook(){


        System.out.println(
                "ID: " + bookId +
                " | Title: " + title +
                " | Author: " + author +
                " | Available: " +
                availableCopies + "/" + totalCopies
        );

    }

}





// ================= STUDENT CLASS =================


class Student {


    private String studentId;

    private String name;

    private String email;


    private ArrayList<Book> borrowedBooks;





    public Student(String studentId, String name, String email){



        if(studentId.isEmpty() || name.isEmpty()){

            throw new IllegalArgumentException("Student details cannot be empty");

        }



        this.studentId = studentId;

        this.name = name;

        this.email = email;


        borrowedBooks = new ArrayList<>();

    }







    public String getStudentId(){

        return studentId;

    }






    public void borrowBook(Book book){

        borrowedBooks.add(book);

    }







    public void returnBook(Book book){

        borrowedBooks.remove(book);

    }







    public void displayStudent(){


        System.out.println(
                "ID: " + studentId +
                " | Name: " + name +
                " | Email: " + email
        );


        System.out.println("Borrowed Books:");



        if(borrowedBooks.isEmpty()){

            System.out.println(" No books borrowed");

        }

        else{


            for(Book b : borrowedBooks){

                System.out.println(" - " + b.getTitle());

            }

        }


    }


}







// ================= LIBRARY CLASS =================


class Library {



    private ArrayList<Book> books;

    private ArrayList<Student> students;





    public Library(){


        books = new ArrayList<>();

        students = new ArrayList<>();

    }







    public void addBook(Book book){


        for(Book b : books){


            if(b.getBookId().equals(book.getBookId())){


                throw new IllegalArgumentException("Book ID already exists");


            }

        }



        books.add(book);


    }







    public void addStudent(Student student){



        for(Student s : students){



            if(s.getStudentId().equals(student.getStudentId())){


                throw new IllegalArgumentException("Student ID already exists");


            }


        }



        students.add(student);


    }








    private Book findBook(String id){


        for(Book b : books){


            if(b.getBookId().equals(id)){


                return b;

            }

        }


        return null;

    }








    private Student findStudent(String id){


        for(Student s : students){


            if(s.getStudentId().equals(id)){


                return s;

            }


        }


        return null;

    }









    public void borrowBook(String studentId, String bookId){



        Student student = findStudent(studentId);

        Book book = findBook(bookId);





        if(student == null){


            System.out.println("Student not found");

            return;

        }




        if(book == null){


            System.out.println("Book not found");

            return;

        }







        if(book.borrowBook()){


            student.borrowBook(book);


            System.out.println("Book borrowed successfully");


        }

        else{


            System.out.println("No copies available");


        }



    }









    public void returnBook(String studentId, String bookId){



        Student student = findStudent(studentId);

        Book book = findBook(bookId);





        if(student == null || book == null){


            System.out.println("Invalid details");

            return;

        }




        book.returnBook();

        student.returnBook(book);



        System.out.println("Book returned successfully");


    }









    public void displayBooks(){



        System.out.println("\n----- Books -----");



        for(Book b : books){


            b.displayBook();


        }


    }








    public void displayStudents(){



        System.out.println("\n----- Students -----");



        for(Student s : students){

            s.displayStudent();

        }

    }

}