package com.example.reto_android.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.reto_android.R;
import com.example.reto_android.model.HistoryItem;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private List<HistoryItem> historyList;

    public HistoryAdapter(List<HistoryItem> historyList) {
        this.historyList = historyList;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        HistoryItem item = historyList.get(position);
        holder.tvMealTitle.setText(item.getMealTitle());
        holder.tvRecommendationDate.setText(item.getRecommendationDate());
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    public void updateHistory(List<HistoryItem> newHistoryList) {
        this.historyList = newHistoryList;
        notifyDataSetChanged();
    }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvMealTitle;
        TextView tvRecommendationDate;

        HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMealTitle = itemView.findViewById(R.id.tvMealTitle);
            tvRecommendationDate = itemView.findViewById(R.id.tvRecommendationDate);
        }
    }
}
