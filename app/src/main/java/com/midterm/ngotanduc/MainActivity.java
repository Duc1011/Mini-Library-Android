package com.midterm.ngotanduc;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.midterm.ngotanduc.adapter.BookAdapter;
import com.midterm.ngotanduc.database.Database;
import com.midterm.ngotanduc.model.Book;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerViewBooks;
    private BookAdapter bookAdapter;
    private Database dbHelper;
    private Button btnViewHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewBooks = findViewById(R.id.recyclerViewBooks);
        btnViewHistory = findViewById(R.id.btnViewHistory);

        dbHelper = new Database(this);

        recyclerViewBooks.setLayoutManager(new LinearLayoutManager(this));
        loadBooks();

        btnViewHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BorrowingHistoryActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBooks();
    }

    private void loadBooks() {
        List<Book> bookList = dbHelper.getAllBooks();
        if (bookAdapter == null) {
            bookAdapter = new BookAdapter(this, bookList);
            recyclerViewBooks.setAdapter(bookAdapter);
        } else {
            bookAdapter.updateBooks(bookList);
        }
    }
}

