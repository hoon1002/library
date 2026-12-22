import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BookRepository repository = new MemoryBookRepository();

        Book book1 = new Book("어린왕자", "생텍쥐페리");
        Book book2 = new Book("어린왕자", "생텍쥐페리");
        repository.save(book1);
        repository.save(book2);
        // repository.delete("어린왕자");
//        System.out.println(repository.findByTitle("어린왕자").size());
//        System.out.println(repository.findByAuthor("생텍쥐페리").size());
//        System.out.println(repository.findAll());
        boolean running = true;
        while (running) {
            System.out.println("1. 전체 보기  2. 제목 검색  3. 대출  4. 저자별 권수  0. 종료");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 4 -> {
                    Map<String, Integer> counts = new HashMap<>();
                    for (Book book : repository.findAll()) {
                        String author = book.getAuthor();
                        counts.put(author, counts.getOrDefault(author, 0) + 1);
                    }
                    System.out.println(counts);
                }
                case 3 -> {
                    System.out.print("대출할 제목: ");
                    String title = scanner.nextLine();
                    Optional<Book> found = repository.findOneByTitle(title);
                    if (found.isPresent()) {
                        try {
                            found.get().borrow();
                            System.out.println("대출 완료!");
                        } catch (IllegalStateException e) {
                            System.out.println(e.getMessage());
                        }

                    } else {
                        System.out.println("그런 책이 없어요");
                    }
                }
                case 2 -> {
                    System.out.print("제목 입력: ");
                    String title = scanner.nextLine();
                    List<Book> found = repository.findByTitle(title);
                    if (found.isEmpty()) {
                        System.out.println("그런 책이 없어요");
                    } else {
                        System.out.println(found);
                    }
                }
                case 1 -> System.out.println(repository.findAll());
                case 0 -> {
                    System.out.println("종료합니다");
                    running = false;
                }
                default -> System.out.println("없는 번호예요");
            }
        }

//        try{
//            book.borrow();
//            book.borrow();
//        }catch (IllegalStateException e){
//            System.out.println(e.getMessage());
//        }

        System.out.println("프로그램 계속 실행");
    }
}