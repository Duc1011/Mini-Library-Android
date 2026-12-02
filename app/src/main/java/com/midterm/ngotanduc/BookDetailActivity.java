package com.midterm.ngotanduc;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.midterm.ngotanduc.database.Database;
import com.midterm.ngotanduc.model.Book;
import com.midterm.ngotanduc.model.BorrowingHistory;
import java.util.Calendar;

public class BookDetailActivity extends AppCompatActivity {
    private TextView tvDetailTitle, tvDetailAuthor, tvDetailYear, tvDetailGenre, tvDetailPages, tvDetailStatus;
    private Button btnBorrowBook, btnBack;
    private Database dbHelper;
    private Book currentBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailAuthor = findViewById(R.id.tvDetailAuthor);
        tvDetailYear = findViewById(R.id.tvDetailYear);
        tvDetailGenre = findViewById(R.id.tvDetailGenre);
        tvDetailPages = findViewById(R.id.tvDetailPages);
        tvDetailStatus = findViewById(R.id.tvDetailStatus);
        btnBorrowBook = findViewById(R.id.btnBorrowBook);
        btnBack = findViewById(R.id.btnBack);

        dbHelper = new Database(this);

        int bookId = getIntent().getIntExtra("BOOK_ID", -1);
        if (bookId != -1) {
            loadBookDetails(bookId);
        }

        btnBorrowBook.setOnClickListener(v -> {
            if (currentBook.getStatus().equals("Available")) {
                borrowBook();
            } else if (currentBook.getStatus().equals("Borrowed")) {
                returnBook();
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadBookDetails(int bookId) {
        currentBook = dbHelper.getBook(bookId);
        if (currentBook != null) {
            tvDetailTitle.setText("Title: " + currentBook.getTitle());
            tvDetailAuthor.setText("Author: " + currentBook.getAuthor());
            tvDetailYear.setText("Publication Year: " + currentBook.getPublicationYear());
            tvDetailGenre.setText("Genre: " + currentBook.getGenre());
            tvDetailPages.setText("Number of Pages: " + currentBook.getNumberOfPages());
            tvDetailStatus.setText("Status: " + currentBook.getStatus());

            if (currentBook.getStatus().equals("Available")) {
                btnBorrowBook.setText("[Borrow Book]");
                btnBorrowBook.setBackgroundColor(getResources().getColor(android.R.color.holo_green_dark));
                tvDetailStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            } else if (currentBook.getStatus().equals("Borrowed")) {
                btnBorrowBook.setText("[Return Book]");
                btnBorrowBook.setBackgroundColor(getResources().getColor(android.R.color.holo_orange_dark));
                tvDetailStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            }
        }
    }

    private void borrowBook() {
        currentBook.setStatus("Borrowed");
        dbHelper.updateBook(currentBook);

        Calendar calendar = Calendar.getInstance();
        long borrowDate = calendar.getTimeInMillis();
        calendar.add(Calendar.DAY_OF_YEAR, 14); // 14 days borrowing period
        long dueDate = calendar.getTimeInMillis();

        BorrowingHistory history = new BorrowingHistory();
        history.setBookId(currentBook.getId());
        history.setBookTitle(currentBook.getTitle());
        history.setBorrowDate(borrowDate);
        history.setDueDate(dueDate);
        history.setReturnDate(0);
        history.setStatus("Active");

        dbHelper.addBorrowingHistory(history);

        Toast.makeText(this, "Book borrowed successfully!", Toast.LENGTH_SHORT).show();
        loadBookDetails(currentBook.getId());
    }

    private void returnBook() {
        currentBook.setStatus("Available");
        dbHelper.updateBook(currentBook);

        BorrowingHistory history = dbHelper.getActiveBorrowingByBookId(currentBook.getId());
        if (history != null) {
            history.setReturnDate(System.currentTimeMillis());
            history.setStatus("Returned");
            dbHelper.updateBorrowingHistory(history);
        }

        Toast.makeText(this, "Book returned successfully!", Toast.LENGTH_SHORT).show();
        loadBookDetails(currentBook.getId());
    }
}

