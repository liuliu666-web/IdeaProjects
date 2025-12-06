package Test31;
import java.io.*;
import java.util.*;
public class LibrarySystem {
    private List<Book> books = new ArrayList<>();
    private static final String FILE_NAME = "books.dat";

    // 添加图书
    public void addBook(String isbn, String title, String author, int stock) {
        books.add(new Book(isbn, title, author, stock));
        System.out.println("添加成功: " + title);
    }

    // 查看所有图书（按ISBN升序）
    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("暂无图书信息");
            return;
        }

        // 按ISBN排序
        books.sort(Comparator.comparing(Book::getIsbn));

        System.out.println("\n===== 图书列表 =====");
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("==================\n");
    }

    // 借书
    public void borrowBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                if (book.getStock() > 0) {
                    book.borrowBook();
                    System.out.println("借书成功: " + book.getTitle());
                } else {
                    System.out.println("库存不足，无法借阅");
                }
                return;
            }
        }
        System.out.println("未找到ISBN为 " + isbn + " 的图书");
    }

    // 还书
    public void returnBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                book.returnBook();
                System.out.println("还书成功: " + book.getTitle());
                return;
            }
        }
        System.out.println("未找到ISBN为 " + isbn + " 的图书");
    }

    // 保存到文件
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(books);
            System.out.println("图书信息已保存到文件");
        } catch (IOException e) {
            System.out.println("保存文件失败: " + e.getMessage());
        }
    }
    // 从文件读取
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("文件不存在，将创建新文件");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            books = (List<Book>) ois.readObject();
            System.out.println("从文件成功加载图书信息");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("读取文件失败: " + e.getMessage());
        }
    }
    // 测试主程序
    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();
        Scanner scanner = new Scanner(System.in);

        // 从文件加载数据
        library.loadFromFile();

        while (true) {
            System.out.println("\n===== 图书管理系统 =====");
            System.out.println("1. 添加图书");
            System.out.println("2. 查看所有图书");
            System.out.println("3. 借书");
            System.out.println("4. 还书");
            System.out.println("5. 保存数据");
            System.out.println("6. 退出系统");
            System.out.print("请选择操作 (1-6): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("请输入有效数字");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("输入ISBN: ");
                    String isbn = scanner.nextLine();
                    System.out.print("输入书名: ");
                    String title = scanner.nextLine();
                    System.out.print("输入作者: ");
                    String author = scanner.nextLine();
                    System.out.print("输入库存: ");
                    int stock = Integer.parseInt(scanner.nextLine());
                    library.addBook(isbn, title, author, stock);
                    break;

                case 2:
                    library.showAllBooks();
                    break;

                case 3:
                    System.out.print("输入要借阅的图书ISBN: ");
                    String borrowIsbn = scanner.nextLine();
                    library.borrowBook(borrowIsbn);
                    break;

                case 4:
                    System.out.print("输入要归还的图书ISBN: ");
                    String returnIsbn = scanner.nextLine();
                    library.returnBook(returnIsbn);
                    break;

                case 5:
                    library.saveToFile();
                    break;

                case 6:
                    System.out.print("是否保存数据？(y/n): ");
                    String save = scanner.nextLine();
                    if (save.equalsIgnoreCase("y")) {
                        library.saveToFile();
                    }
                    System.out.println("退出系统");
                    scanner.close();
                    return;

                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }
}