package com.techcare.services.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare.services.R;
import com.techcare.services.models.Service;
import java.util.List;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ViewHolder> {

    private List<Service> services;
    private OnServiceClickListener listener;

    public interface OnServiceClickListener {
        void onServiceClick(Service service);
    }

    public ServiceAdapter(List<Service> services, OnServiceClickListener listener) {
        this.services = services;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Service service = services.get(position);
        holder.tvServiceName.setText(service.getServiceName());
        holder.tvDescription.setText(service.getDescription());
        holder.tvCategory.setText(service.getCategory());

        int iconResId = holder.itemView.getContext().getResources().getIdentifier(
                "ic_" + service.getIcon(), "drawable", holder.itemView.getContext().getPackageName());
        if (iconResId != 0) {
            holder.ivServiceIcon.setImageResource(iconResId);
        } else {
            holder.ivServiceIcon.setImageResource(R.drawable.ic_techcare_logo); // Fallback
        }

        holder.cardView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onServiceClick(service);
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvServiceName, tvDescription, tvCategory;
        android.widget.ImageView ivServiceIcon;

        ViewHolder(View view) {
            super(view);
            cardView = view.findViewById(R.id.cardService);
            tvServiceName = view.findViewById(R.id.tvServiceName);
            tvDescription = view.findViewById(R.id.tvDescription);
            tvCategory = view.findViewById(R.id.tvCategory);
            ivServiceIcon = view.findViewById(R.id.ivServiceIcon);
        }
    }
}
