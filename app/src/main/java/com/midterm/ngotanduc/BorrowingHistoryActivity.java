package com.midterm.ngotanduc;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.midterm.ngotanduc.adapter.BorrowingHistoryAdapter;
import com.midterm.ngotanduc.database.Database;
import com.midterm.ngotanduc.model.BorrowingHistory;
import java.util.List;

public class BorrowingHistoryActivity extends AppCompatActivity implements BorrowingHistoryAdapter.OnHistoryUpdateListener {
    private RecyclerView recyclerViewHistory;
    private BorrowingHistoryAdapter historyAdapter;
    private Database dbHelper;
    private Button btnBackToMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_borrowing_history);

        recyclerViewHistory = findViewById(R.id.recyclerViewHistory);
        btnBackToMain = findViewById(R.id.btnBackToMain);

        dbHelper = new Database(this);

        recyclerViewHistory.setLayoutManager(new LinearLayoutManager(this));
        loadBorrowingHistory();

        btnBackToMain.setOnClickListener(v -> finish());
    }

    private void loadBorrowingHistory() {
        List<BorrowingHistory> historyList = dbHelper.getAllBorrowingHistory();
        if (historyAdapter == null) {
            historyAdapter = new BorrowingHistoryAdapter(this, historyList, this);
            recyclerViewHistory.setAdapter(historyAdapter);
        } else {
            historyAdapter.updateHistory(historyList);
        }
    }

    @Override
    public void onHistoryUpdated() {
        loadBorrowingHistory();
    }
}

