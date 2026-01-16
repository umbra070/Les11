//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Author firstAuthor = new Author("Василий", "Пупкин");
        Author secondAuthor = new Author("Джон", "Сноу");
        Book firstBook = new Book("Как приручить дракона не привлекая внимания санитаров", firstAuthor, 2026);
        Book secondBook = new Book("Пошаговая инструкция захвата воображаемого мира соседа", secondAuthor, 2025);
        firstBook.setYear(2020);
        System.out.println(firstBook.toString());
        System.out.println(secondBook.toString());
    }
}

class Book {
    private String name = "";
    private Author author;
    private int year = 0;

    public Book(String name, Author author, int year) {
        try {
            this.name = name;
            this.author = author;
            this.year = year;
            if (author == null) {
                throw new Exception("Поле Автор не может быть пустым");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public String getName() {
        return name;
    }

    public Author getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
    @Override
    public String toString() {
        String outputResalt = String.format("Название книги: %s | Автор: %s %s | Год издания: %d", name, author.getFirstName(), author.getLastName(), year);
        return outputResalt;
    }
}

class Author {
    private String firstName = "";
    private String lastName = "";

    public Author(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}