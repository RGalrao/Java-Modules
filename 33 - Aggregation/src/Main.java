public class Main {
    public static void main(String[] args){

        // Aggregation is when an object can contain another object as part of its structure
        // these objects CAN exist separately.

        Book book1 = new Book("HP 1", 342);
        Book book2 = new Book("HP 2", 434);
        Book book3 = new Book("HP 3", 632);
        Book book4 = new Book("HP 4", 381);
        Book book5 = new Book("HP 5", 835);


        System.out.println(book2.displayInfo());

        Book[] books = {book1,book2,book3,book4,book5};



        Library library = new Library("Lelo",1850, books);

        library.displayInfo();

        // a livraria contem objetos ( livros na sua estrutura.
        // ambos funcionam separadamente ou um sem o outro ( desde que haja um array de livros que pode estar vazio.

        Book[] books0 = {};
        Library library0 = new Library("Empty", 2220, books0);
        library0.displayInfo();

    }
}
