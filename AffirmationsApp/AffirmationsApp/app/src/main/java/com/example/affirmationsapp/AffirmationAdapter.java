package com.example.affirmationsapp; // ابقي سطر الـ package الأصلي الموجود في ملفك

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {

    private final List<AffirmationItem> affirmationList;
    public AffirmationAdapter(List<AffirmationItem> affirmationList) {
        this.affirmationList = affirmationList;
    }
    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);
        return new AffirmationViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
        AffirmationItem item = affirmationList.get(position);
        holder.image1.setImageResource(item.getImageResId());
        holder.Text1.setText(item.getQuoteText());
    }
    @Override
    public int getItemCount() {
        return affirmationList.size();
    }
    static class AffirmationViewHolder extends RecyclerView.ViewHolder {
        ImageView image1;
        TextView Text1;
        public AffirmationViewHolder(@NonNull View itemView) {
            super(itemView);
            image1 = itemView.findViewById(R.id.image1);
            Text1 = itemView.findViewById(R.id.Text1);
        }
    }
}

