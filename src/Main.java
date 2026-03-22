import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EbatelKnig library = new EbatelKnig();
        while (true) {
            System.out.println("Меню");
            System.out.println("Выберите действие:");
            System.out.println("1. Добавить книгу");
            System.out.println("2. Удалить книгу");
            System.out.println("3. Найти книгу");
            System.out.println("4. Показать все книги");
            System.out.println("5. Выход");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    try {
                        System.out.print("Тип книги (1 - Печатная, 2 - Электронная): ");
                        int type = Integer.parseInt(scanner.nextLine());
                        System.out.print("Укажите её ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Название книги: ");
                        String title = scanner.nextLine();
                        System.out.print("Автор: ");
                        String author = scanner.nextLine();
                        System.out.print("Год: ");
                        int year = Integer.parseInt(scanner.nextLine());

                        Book book;
                        if (type == 1) {
                            System.out.print("Кол-во страниц: ");
                            int pages = Integer.parseInt(scanner.nextLine());
                            book = new PrintedBook(id, title, author, year, pages);
                        } else {
                            System.out.print("Укажите размер: ");
                            double size = Double.parseDouble(scanner.nextLine());
                            book = new EBook(id, title, author, year, size);
                        }

                        if (library.addBook(book)) {
                            System.out.println("Успешно добавлено." + "\n");
                            }
                        else System.out.println("Ошибка: ID занят." + "\n");

                    } catch (Exception e) {
                        System.out.println("Ошибка ввода данных." + "\n");
                    }
                    break;

                case "2":
                    System.out.print("Введите ID: ");
                    try {
                        int idRem = Integer.parseInt(scanner.nextLine());
                        if (library.removeBook(idRem)) {
                            System.out.println("Книга удалена.");
                        }
                        else System.out.println("Не найдено.");
                    } catch (Exception e) {
                        System.out.println("ID должен быть числом." + "\n");
                    }
                    break;

                case "3":
                    System.out.print("Название: ");
                    String name = scanner.nextLine();
                    List<Book> results = library.findBookByTitle(name);
                    if (results.isEmpty()) {
                        System.out.println("Ничего не найдено." + "\n");
                    }
                    else
                        for(int i = 0; i < results.size(); i++) {
                            System.out.println(results.get(i));
                        }
                    break;

                case "4":
                    library.listAllBooks();
                    break;

                default:
                    System.out.println("Неверный пункт." + "\n" );
            }
        }
        }


    }




