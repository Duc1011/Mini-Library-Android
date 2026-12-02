package com.midterm.ngotanduc.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.midterm.ngotanduc.R;
import com.midterm.ngotanduc.database.Database;
import com.midterm.ngotanduc.model.BorrowingHistory;
import java.util.List;
import java.util.Calendar;

public class BorrowingHistoryAdapter extends RecyclerView.Adapter<BorrowingHistoryAdapter.HistoryViewHolder> {
    private Context context;
    private List<BorrowingHistory> historyList;
    private Database dbHelper;
    private OnHistoryUpdateListener listener;

    public interface OnHistoryUpdateListener {
        void onHistoryUpdated();
    }

    public BorrowingHistoryAdapter(Context context, List<BorrowingHistory> historyList, OnHistoryUpdateListener listener) {
        this.context = context;
        this.historyList = historyList;
        this.dbHelper = new Database(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_borrowing_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        BorrowingHistory history = historyList.get(position);

        holder.tvBookTitle.setText(history.getBookTitle());

        int daysRemaining = history.getDaysRemaining();
        if (daysRemaining < 0) {
            holder.tvStatus.setText("Overdue");
            holder.tvStatus.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
        } else {
            holder.tvStatus.setText(daysRemaining + " days remaining");
            holder.tvStatus.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
        }

        holder.btnRenew.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(history.getDueDate());
            calendar.add(Calendar.DAY_OF_YEAR, 7);

            history.setDueDate(calendar.getTimeInMillis());
            dbHelper.updateBorrowingHistory(history);

            Toast.makeText(context, "Borrowing period extended by 7 days", Toast.LENGTH_SHORT).show();

            if (listener != null) {
                listener.onHistoryUpdated();
            }
        });
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    public void updateHistory(List<BorrowingHistory> newHistoryList) {
        this.historyList = newHistoryList;
        notifyDataSetChanged();
    }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvBookTitle, tvStatus;
        Button btnRenew;

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBookTitle = itemView.findViewById(R.id.tvHistoryBookTitle);
            tvStatus = itemView.findViewById(R.id.tvHistoryStatus);
            btnRenew = itemView.findViewById(R.id.btnRenew);
        }
    }
}

