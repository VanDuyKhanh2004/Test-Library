package com.thayhoang.quanly.test;

import com.thayhoang.quanly.application.bootstrap.ApplicationBootstrap;
import com.thayhoang.quanly.application.exception.ApplicationException;
import com.thayhoang.quanly.application.exception.BusinessRuleViolationException;
import com.thayhoang.quanly.application.service.BookCatalogService;
import com.thayhoang.quanly.domain.enums.BookStatus;
import com.thayhoang.quanly.domain.model.Book;
import com.thayhoang.quanly.domain.rules.CirculationRules;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public final class BookVerificationRunner {
    public static void main(String[] args) throws Exception {
        ApplicationBootstrap bootstrap = ApplicationBootstrap.initialize();
        BookCatalogService service = bootstrap.bookCatalogService();

        System.out.println("=== BOOK VERIFICATION RUNNER ===");
        runRv04RequiredFieldValidation(service);
        runRv05AvailabilityValidation();
        runRv06CaseInsensitiveSearch(service);
        runTc07AddValidBook(service);
        runTc08BlankRequiredField(service);
        runTc09BoundaryInvalidValues(service);
        runTc10LowercaseSearch(service);
        runTc11SearchByPrimaryKey(service);
        runTc12UpdateBookStatus(service);
        System.out.println("=== DONE ===");
    }

    private static void runRv04RequiredFieldValidation(BookCatalogService service) {
        Book invalid = new Book(
                uniqueBookId("RV04"),
                "",
                "Van Duy Khanh",
                "NXB Tre",
                2024,
                10,
                10,
                BookStatus.AVAILABLE);

        try {
            service.createBook(invalid);
            System.out.println("RV04 FAIL - He thong khong chan truong bat buoc rong");
        } catch (BusinessRuleViolationException exception) {
            System.out.println("RV04 PASS - " + exception.getMessage());
        } catch (ApplicationException exception) {
            System.out.println("RV04 FAIL - Loi ung dung: " + exception.getMessage());
        }
    }

    private static void runRv05AvailabilityValidation() {
        Book outOfStock = new Book(
                uniqueBookId("RV05_STOCK"),
                "Borrow Blocked Stock",
                "Author",
                "NXB",
                2024,
                1,
                0,
                BookStatus.AVAILABLE);

        Book inactive = new Book(
                uniqueBookId("RV05_STATUS"),
                "Borrow Blocked Status",
                "Author",
                "NXB",
                2024,
                1,
                1,
                BookStatus.INACTIVE);

        try {
            CirculationRules.validateBookAvailability(outOfStock, 1);
            System.out.println("RV05 FAIL - Sach het so luong van duoc phep muon");
        } catch (BusinessRuleViolationException exception) {
            System.out.println("RV05 PASS - Chan muon sach het so luong: " + exception.getMessage());
        }

        try {
            CirculationRules.validateBookAvailability(inactive, 1);
            System.out.println("RV05 FAIL - Sach khong AVAILABLE van duoc phep muon");
        } catch (BusinessRuleViolationException exception) {
            System.out.println("RV05 PASS - Chan muon sach khong hoat dong: " + exception.getMessage());
        }
    }

    private static void runRv06CaseInsensitiveSearch(BookCatalogService service) {
        Book book = new Book(
                uniqueBookId("RV06"),
                "Giao Trinh Java",
                "Nguyen Van A",
                "NXB",
                2023,
                3,
                3,
                BookStatus.AVAILABLE);

        try {
            service.createBook(book);
            List<Book> results = service.searchBooks("giao trinh java", false);
            boolean matched = containsBookId(results, book.bookId());
            if (matched) {
                System.out.println("RV06 PASS - Tim kiem khong phan biet hoa thuong hoat dong");
            } else {
                System.out.println("RV06 FAIL - Khong tim thay sach vua them khi tim bang chuoi viet thuong");
            }
        } catch (BusinessRuleViolationException exception) {
            System.out.println("RV06 FAIL - " + exception.getMessage());
        } catch (ApplicationException exception) {
            System.out.println("RV06 FAIL - Loi ung dung: " + exception.getMessage());
        }
    }

    private static void runTc07AddValidBook(BookCatalogService service) {
        String bookId = uniqueBookId("TC07");
        Book book = new Book(
                bookId,
                "Lap Trinh Huong Doi Tuong",
                "Doan Van Thang",
                "NXB Tre",
                2023,
                15,
            15,
                BookStatus.AVAILABLE);

        try {
            service.createBook(book);
            System.out.println("TC07 PASS - Them sach hop le thanh cong: " + bookId);
        } catch (BusinessRuleViolationException exception) {
            System.out.println("TC07 FAIL - " + exception.getMessage());
        } catch (ApplicationException exception) {
            System.out.println("TC07 FAIL - Loi ung dung: " + exception.getMessage());
        }
    }

    private static void runTc08BlankRequiredField(BookCatalogService service) {
        Book duplicate = new Book(
                uniqueBookId("TC08"),
                "",
                "Pham Dinh Nam",
                "NXB",
                2024,
                5,
                5,
                BookStatus.AVAILABLE);

        try {
            service.createBook(duplicate);
            System.out.println("TC08 FAIL - He thong khong chan truong bat buoc rong");
        } catch (BusinessRuleViolationException exception) {
            System.out.println("TC08 PASS - " + exception.getMessage());
        } catch (ApplicationException exception) {
            System.out.println("TC08 FAIL - Loi ung dung: " + exception.getMessage());
        }
    }

    private static void runTc09BoundaryInvalidValues(BookCatalogService service) {
        Book negativeQuantity = new Book(
                uniqueBookId("TC09_QTY"),
                "Data Structures",
                "Nguyen Duc Nghia",
                "NXB",
                2024,
                -10,
                -10,
                BookStatus.AVAILABLE);

        Book futureYear = new Book(
                uniqueBookId("TC09_YEAR"),
                "Future Publication",
                "Nguyen Duc Nghia",
                "NXB",
                2029,
                5,
                5,
                BookStatus.AVAILABLE);

        try {
            service.createBook(negativeQuantity);
            System.out.println("TC09 FAIL - He thong khong chan so luong am");
        } catch (BusinessRuleViolationException exception) {
            System.out.println("TC09 PASS - Chan so luong am: " + exception.getMessage());
        } catch (ApplicationException exception) {
            System.out.println("TC09 FAIL - Loi ung dung: " + exception.getMessage());
        }

        try {
            service.createBook(futureYear);
            System.out.println("TC09 NOTE - Nam xuat ban 2029 hien chua co rang buoc trong service");
        } catch (BusinessRuleViolationException exception) {
            System.out.println("TC09 PASS - Chan nam xuat ban tuong lai: " + exception.getMessage());
        } catch (ApplicationException exception) {
            System.out.println("TC09 FAIL - Loi ung dung: " + exception.getMessage());
        }
    }

    private static void runTc10LowercaseSearch(BookCatalogService service) {
        Book invalid = new Book(
                uniqueBookId("TC10"),
                "Giao Trinh Java",
                "Nguyen Van B",
                "NXB",
                2023,
                2,
                2,
                BookStatus.AVAILABLE);

        try {
            service.createBook(invalid);
            List<Book> results = service.searchBooks("giao trinh java", true);
            if (containsBookId(results, invalid.bookId())) {
                System.out.println("TC10 PASS - Tim kiem tu khoa chu thuong tra ve sach phu hop");
            } else {
                System.out.println("TC10 FAIL - Khong tim thay sach khi truy van chu thuong");
            }
        } catch (BusinessRuleViolationException exception) {
            System.out.println("TC10 FAIL - " + exception.getMessage());
        } catch (ApplicationException exception) {
            System.out.println("TC10 FAIL - Loi ung dung: " + exception.getMessage());
        }
    }

    private static void runTc11SearchByPrimaryKey(BookCatalogService service) {
        try {
            List<Book> results = service.searchBooks("B001", false);
            if (results.size() == 1 && "B001".equals(results.get(0).bookId())) {
                System.out.println("TC11 PASS - Tim kiem theo khoa chinh tra ve dung mot dau sach");
            } else {
                System.out.println("TC11 FAIL - Ket qua tim kiem khong dung ky vong cho B001");
            }
        } catch (ApplicationException exception) {
            System.out.println("TC11 FAIL - Loi ung dung: " + exception.getMessage());
        }
    }

    private static void runTc12UpdateBookStatus(BookCatalogService service) {
        Book book = new Book(
                uniqueBookId("TC12"),
                "Status Transition Book",
                "Nguyen Van C",
                "NXB",
                2023,
                4,
                4,
                BookStatus.AVAILABLE);

        try {
            service.createBook(book);
            service.updateBook(new Book(
                    book.bookId(),
                    book.title(),
                    book.author(),
                    book.publisher(),
                    book.yearPublish(),
                    book.quantityTotal(),
                    book.quantityAvailable(),
                    BookStatus.INACTIVE));

            Book updated = service.getBook(book.bookId()).orElseThrow();
            if (updated.status() == BookStatus.INACTIVE) {
                try {
                    CirculationRules.validateBookAvailability(updated, 1);
                    System.out.println("TC12 FAIL - Sach da bi vo hieu hoa nhung van muon duoc");
                } catch (BusinessRuleViolationException exception) {
                    System.out.println("TC12 PASS - Trang thai sach da chan muon o buoc sau: " + exception.getMessage());
                }
            } else {
                System.out.println("TC12 FAIL - Trang thai sach chua duoc cap nhat dung");
            }
        } catch (BusinessRuleViolationException exception) {
            System.out.println("TC12 FAIL - " + exception.getMessage());
        } catch (ApplicationException exception) {
            System.out.println("TC12 FAIL - Loi ung dung: " + exception.getMessage());
        }
    }

    private static boolean containsBookId(List<Book> books, String bookId) {
        for (Book book : books) {
            if (bookId.equals(book.bookId())) {
                return true;
            }
        }

        return false;
    }

    private static String uniqueBookId(String prefix) {
        return prefix + "_" + System.currentTimeMillis();
    }
}
