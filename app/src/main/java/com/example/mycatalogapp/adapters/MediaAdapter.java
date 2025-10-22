package com.example.mycatalogapp.adapters;

import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.mycatalogapp.R;
import com.example.mycatalogapp.models.MediaItem;
import java.util.List;

public class MediaAdapter extends RecyclerView.Adapter<MediaAdapter.ViewHolder> {
    public interface OnItemClick {
        void onClick(MediaItem item);
    }

    List<MediaItem> list;
    OnItemClick listener;

    public MediaAdapter(List<MediaItem> list, OnItemClick listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_media, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MediaItem item = list.get(position);
        holder.title.setText(item.getTitle());
        Glide.with(holder.itemView.getContext()).load(item.getImageUrl()).into(holder.image);
        holder.itemView.setOnClickListener(v -> listener.onClick(item));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        ImageView image;
        ViewHolder(View v) {
            super(v);
            title = v.findViewById(R.id.mediaTitle);
            image = v.findViewById(R.id.mediaImage);
        }
    }
}
