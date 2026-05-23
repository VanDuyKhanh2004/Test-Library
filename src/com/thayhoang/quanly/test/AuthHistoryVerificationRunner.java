package com.thayhoang.quanly.test;

import com.thayhoang.quanly.application.bootstrap.ApplicationBootstrap;
import com.thayhoang.quanly.application.service.AuthenticationService;
import com.thayhoang.quanly.application.service.BookCatalogService;
import com.thayhoang.quanly.application.service.CirculationService;
import com.thayhoang.quanly.application.service.HistoryService;
import com.thayhoang.quanly.application.service.ReaderManagementService;
import com.thayhoang.quanly.application.service.dto.AuthenticatedSession;
import com.thayhoang.quanly.application.service.dto.LoanReceipt;
import com.thayhoang.quanly.domain.enums.ReaderStatus;
import com.thayhoang.quanly.domain.model.Book;
import com.thayhoang.quanly.domain.model.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public final class AuthHistoryVerificationRunner {
    private AuthHistoryVerificationRunner() {
    }

    public static void main(String[] args) throws Exception {
        ApplicationBootstrap bootstrap = ApplicationBootstrap.initialize();

        AuthenticationService authenticationService = bootstrap.authenticationService();
        HistoryService historyService = bootstrap.historyService();
        ReaderManagementService readerManagementService = bootstrap.readerManagementService();
        BookCatalogService bookCatalogService = bootstrap.bookCatalogService();
        CirculationService circulationService = bootstrap.circulationService();

        System.out.println("=== AUTH & HISTORY VERIFICATION RUNNER ===");
        runRv01LoginFailureUiState();
        runRv02HistoryIdConsistency(
            authenticationService,
            historyService,
            readerManagementService,
            circulationService,
            bookCatalogService);
        runRv03PasswordMaskAndEnterHotkey();

        runTc01LoginSuccess(authenticationService);
        runTc02LoginEmptyFields(authenticationService);
        runTc03WrongPassword(authenticationService);
        runTc04UnknownUsername(authenticationService);
        runTc05ReaderHistoryWithData(
            authenticationService,
            historyService,
            readerManagementService,
            circulationService,
            bookCatalogService);
        runTc06ReaderHistoryEmpty(authenticationService, historyService, readerManagementService, circulationService, bookCatalogService);
        System.out.println("=== DONE ===");
    }

    private static void runRv01LoginFailureUiState() {
        String source = readLoginDialogSource();
        boolean hasWarningMessage = source.contains("Tai khoan hoac mat khau khong dung.")
                && source.contains("JOptionPane.WARNING_MESSAGE");
        boolean doesNotClearFields = !source.contains("usernameField.setText(\"\")")
                && !source.contains("passwordField.setText(\"\")");
        boolean doesNotMoveFocus = !source.contains("requestFocus")
                && !source.contains("requestFocusInWindow")
                && !source.contains("grabFocus");

        if (hasWarningMessage && doesNotClearFields && doesNotMoveFocus) {
            System.out.println("RV01 PASS - Dang nhap that bai hien canh bao va giu nguyen du lieu/focus");
            return;
        }

        System.out.println("RV01 FAIL - Chua dat du bo dieu kien canh bao va giu nguyen trang thai form");
    }

    private static void runRv02HistoryIdConsistency(
            AuthenticationService authenticationService,
            HistoryService historyService,
            ReaderManagementService readerManagementService,
            CirculationService circulationService,
            BookCatalogService bookCatalogService) {
        Optional<AuthenticatedSession> session = authenticationService.login("admin", "admin123");
        if (session.isEmpty()) {
            System.out.println("RV02 FAIL - Khong dang nhap duoc de kiem thu dong bo lich su");
            return;
        }

        Optional<String> anyBookId = pickAnyAvailableBookId(bookCatalogService);
        if (anyBookId.isEmpty()) {
            System.out.println("RV02 FAIL - Khong co sach kha dung de tao phieu muon mau");
            return;
        }

        String readerId = createActiveReader(readerManagementService, "RV02");
        if (readerId.isEmpty()) {
            System.out.println("RV02 FAIL - Khong tao duoc doc gia ACTIVE de kiem thu lich su");
            return;
        }

        try {
            LoanReceipt receipt = circulationService.createLoan(readerId, session.get().librarianId(), List.of(anyBookId.get()));
            var history = historyService.getReaderHistory(readerId);

            boolean found = false;
            for (var record : history) {
                if (record.loan().loanId().equals(receipt.loan().loanId())
                        && readerId.equals(record.loan().readerId())
                        && session.get().librarianId().equals(record.loan().librarianId())
                        && readerId.equals(record.reader().readerId())) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println("RV02 PASS - Du lieu lich su dong bo dung ID giua loan, reader va librarian");
            } else {
                System.out.println("RV02 FAIL - Khong tim thay ban ghi lich su co ID dong bo nhu ky vong");
            }
        } catch (RuntimeException exception) {
            System.out.println("RV02 FAIL - Loi khi truy van lich su: " + exception.getMessage());
        }
    }

    private static void runRv03PasswordMaskAndEnterHotkey() {
        String source = readLoginDialogSource();
        boolean usesPasswordMask = source.contains("JPasswordField");
        boolean supportsEnterHotkey = source.contains("setDefaultButton(loginButton)");

        if (usesPasswordMask && supportsEnterHotkey) {
            System.out.println("RV03 PASS - Co JPasswordField va Enter hotkey cho nut Dang nhap");
            return;
        }

        System.out.println("RV03 FAIL - Chua cau hinh day du bao mat mat khau hoac phim Enter");
    }

    private static void runTc01LoginSuccess(AuthenticationService authenticationService) {
        Optional<AuthenticatedSession> session = authenticationService.login("admin", "admin123");
        if (session.isPresent()) {
            System.out.println("TC01 PASS - Dang nhap thanh cong voi tai khoan hop le");
            return;
        }

        System.out.println("TC01 FAIL - Dang nhap that bai voi tai khoan hop le");
    }

    private static void runTc02LoginEmptyFields(AuthenticationService authenticationService) {
        Optional<AuthenticatedSession> session = authenticationService.login("", "");
        if (session.isEmpty()) {
            System.out.println("TC02 PASS - Du lieu trong bi chan dang nhap");
            return;
        }

        System.out.println("TC02 FAIL - He thong chap nhan dang nhap khi de trong du lieu");
    }

    private static void runTc03WrongPassword(AuthenticationService authenticationService) {
        Optional<AuthenticatedSession> session = authenticationService.login("admin", "sai_mat_khau");
        if (session.isEmpty()) {
            System.out.println("TC03 PASS - Sai mat khau bi tu choi dang nhap");
            return;
        }

        System.out.println("TC03 FAIL - Sai mat khau nhung van dang nhap duoc");
    }

    private static void runTc04UnknownUsername(AuthenticationService authenticationService) {
        Optional<AuthenticatedSession> session = authenticationService.login("unknown_user", "password123");
        if (session.isEmpty()) {
            System.out.println("TC04 PASS - Tai khoan khong ton tai bi tu choi dang nhap");
            return;
        }

        System.out.println("TC04 FAIL - Tai khoan khong ton tai nhung van dang nhap duoc");
    }

    private static void runTc05ReaderHistoryWithData(
            AuthenticationService authenticationService,
            HistoryService historyService,
            ReaderManagementService readerManagementService,
            CirculationService circulationService,
            BookCatalogService bookCatalogService) {
        Optional<AuthenticatedSession> session = authenticationService.login("admin", "admin123");
        if (session.isEmpty()) {
            System.out.println("TC05 FAIL - Dang nhap that bai nen khong the kiem thu lich su");
            return;
        }

        Optional<String> anyBookId = pickAnyAvailableBookId(bookCatalogService);
        if (anyBookId.isEmpty()) {
            System.out.println("TC05 FAIL - Khong co sach kha dung de tao du lieu lich su");
            return;
        }

        String readerId = createActiveReader(readerManagementService, "TC05");
        if (readerId.isEmpty()) {
            System.out.println("TC05 FAIL - Khong tao duoc doc gia ACTIVE de kiem thu lich su");
            return;
        }

        try {
            circulationService.createLoan(readerId, session.get().librarianId(), List.of(anyBookId.get()));
            List<com.thayhoang.quanly.application.service.dto.LoanRecord> history = historyService.getReaderHistory(readerId);
            if (!history.isEmpty()) {
                System.out.println("TC05 PASS - Tai duoc lich su muon tra cua doc gia len bang du lieu");
            } else {
                System.out.println("TC05 FAIL - Lich su tra ve rong du da tao giao dich");
            }
        } catch (RuntimeException exception) {
            System.out.println("TC05 FAIL - Loi khi tai lich su: " + exception.getMessage());
        }
    }

    private static void runTc06ReaderHistoryEmpty(
            AuthenticationService authenticationService,
            HistoryService historyService,
            ReaderManagementService readerManagementService,
            CirculationService circulationService,
            BookCatalogService bookCatalogService) {
        String readerId = uniqueReaderId("TD04");
        Reader reader = new Reader(
                readerId,
                "Reader No Loan",
                "0909000000",
                "noloan@example.com",
                3,
                ReaderStatus.ACTIVE);

        try {
            readerManagementService.createReader(reader);
        } catch (RuntimeException exception) {
            System.out.println("TC06 FAIL - Khong tao duoc doc gia moi: " + exception.getMessage());
            return;
        }

        List<com.thayhoang.quanly.application.service.dto.LoanRecord> history = historyService.getReaderHistory(readerId);
        if (history.isEmpty()) {
            System.out.println("TC06 PASS - Reader moi chua co giao dich thi lich su tra ve rong");
        } else {
            System.out.println("TC06 FAIL - Reader moi nhung lich su khong rong");
        }

        Optional<AuthenticatedSession> session = authenticationService.login("admin", "admin123");
        Optional<String> anyBookId = pickAnyAvailableBookId(bookCatalogService);
        if (session.isPresent() && anyBookId.isPresent()) {
            circulationService.createLoan(readerId, session.get().librarianId(), List.of(anyBookId.get()));
            List<com.thayhoang.quanly.application.service.dto.LoanRecord> reloadedHistory = historyService.getReaderHistory(readerId);
            if (!reloadedHistory.isEmpty()) {
                System.out.println("TC06 INFO - Sau khi tao giao dich, lich su da co du lieu dung ky vong");
            }
        }
    }

    private static Optional<String> pickAnyAvailableBookId(BookCatalogService bookCatalogService) {
        List<Book> books = bookCatalogService.searchBooks("", true);
        if (books.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(books.get(0).bookId());
    }

    private static String readLoginDialogSource() {
        try {
            Path sourcePath = Path.of("src", "com", "thayhoang", "quanly", "ui", "LoginDialog.java");
            return Files.readString(sourcePath);
        } catch (Exception exception) {
            return "";
        }
    }

    private static String uniqueReaderId(String prefix) {
        return prefix + "_" + System.currentTimeMillis();
    }

    private static String createActiveReader(ReaderManagementService readerManagementService, String prefix) {
        String readerId = uniqueReaderId(prefix + "_READER");
        Reader reader = new Reader(
                readerId,
                "Auto Test Reader " + prefix,
                "090" + Math.abs(readerId.hashCode() % 1_000_0000),
                readerId.toLowerCase() + "@example.com",
                3,
                ReaderStatus.ACTIVE);
        try {
            readerManagementService.createReader(reader);
            return readerId;
        } catch (RuntimeException exception) {
            return "";
        }
    }
}