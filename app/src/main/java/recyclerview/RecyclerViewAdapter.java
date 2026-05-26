package recyclerview;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;

import com.bumptech.glide.Glide;
import com.example.prak12.Presiden;
import com.example.prak12.R;
import com.example.prak12.databinding.GridItemBinding;
import com.example.prak12.databinding.RowItemBinding;

import java.util.List;

public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.RecyclerViewHolder>{

    private final Context context;
    private boolean isGrid = false;
    private final List<Presiden> list; // penampung data dari class Presiden

    public RecyclerViewAdapter(Context context, List<Presiden> list) {
        this.context = context;
        this.list = list;
    }

    public void setViewType(boolean isGrid) {
        this.isGrid = isGrid;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RecyclerViewAdapter.RecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (isGrid) {
            // Inflate layout untuk Grid
            GridItemBinding gridBinding = GridItemBinding.inflate(
                    LayoutInflater.from(parent.getContext()), parent, false);
            return new RecyclerViewHolder(gridBinding.getRoot());
        } else {
            // Inflate layout untuk Row/List
            RowItemBinding rowBinding = RowItemBinding.inflate(
                    LayoutInflater.from(parent.getContext()), parent, false);
            return new RecyclerViewHolder(rowBinding.getRoot());
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerViewAdapter.RecyclerViewHolder holder, int position) {

        Presiden presiden = list.get(position);

        holder.tvName.setText(presiden.getName());
        holder.tvDesc.setText(presiden.getRemarks());

        Glide.with(context)
                .load(presiden.getPhoto())
                .into(holder.imgPhoto);

        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, presiden.getName(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class RecyclerViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPhoto;
        TextView tvName, tvDesc;

        public RecyclerViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPhoto = itemView.findViewById(R.id.img_item_photo);
            tvName = itemView.findViewById(R.id.tv_item_name);
            tvDesc = itemView.findViewById(R.id.tv_item_desc);
        }
    }
}
