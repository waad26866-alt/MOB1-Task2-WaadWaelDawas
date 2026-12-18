package com.example.courses; // عدّليها لاسم حزمة مشروعك

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.courses.CourseItem;
import com.example.courses.R;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {
    private final List<CourseItem> courseList;
    public CourseAdapter(List<CourseItem> courseList) {
        this.courseList = courseList;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        CourseItem item = courseList.get(position);
        holder.CourseImage.setImageResource(item.getImageResId());
        holder.CourseTitle.setText(item.getTitle());
        holder.CourseCount.setText(String.valueOf(item.getLessonCount()));
    }
    @Override
    public int getItemCount() {
        return courseList.size();
    }
    static class CourseViewHolder extends RecyclerView.ViewHolder {
        ImageView CourseImage;
        TextView CourseTitle;
        TextView CourseCount;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            CourseImage = itemView.findViewById(R.id.imageView);
            CourseTitle = itemView.findViewById(R.id.CourseTitle);
            CourseCount = itemView.findViewById(R.id.CourseCount);
        }
    }
}
