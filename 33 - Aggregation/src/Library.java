public class Library {
    String name;
    int year;
    Book[] books;

    Library(String name, int year, Book[] books){
        this.name = name;
        this.year = year;
        this.books = books;
    }

    void displayInfo(){
        System.out.println("A livraria " + this.name + " abriu em " + this.year + ".");
        System.out.println("A livraria contém os livros:");
        for (Book book : books){
            System.out.println(book.displayInfo());
        }
    }
}
