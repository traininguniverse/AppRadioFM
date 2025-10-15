package com.example.appradiofm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class StationAdapter extends RecyclerView.Adapter<StationAdapter.StationViewHolder> {
    
    private List<RadioStation> stations;
    private OnStationClickListener listener;

    public interface OnStationClickListener {
        void onPlayClick(RadioStation station);
        void onDeleteClick(RadioStation station);
    }

    public StationAdapter(List<RadioStation> stations, OnStationClickListener listener) {
        this.stations = stations;
        this.listener = listener;
    }

    @NonNull
    @Override
    public StationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.station_item, parent, false);
        return new StationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StationViewHolder holder, int position) {
        RadioStation station = stations.get(position);
        holder.bind(station);
    }

    @Override
    public int getItemCount() {
        return stations.size();
    }

    public void updateStations(List<RadioStation> newStations) {
        this.stations = newStations;
        notifyDataSetChanged();
    }

    class StationViewHolder extends RecyclerView.ViewHolder {
        private TextView nameTextView;
        private TextView urlTextView;
        private ImageButton playButton;
        private ImageButton deleteButton;

        public StationViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.stationName);
            urlTextView = itemView.findViewById(R.id.stationUrl);
            playButton = itemView.findViewById(R.id.playButton);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }

        public void bind(RadioStation station) {
            nameTextView.setText(station.getName());
            urlTextView.setText(station.getUrl());

            playButton.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onPlayClick(station);
                }
            });

            deleteButton.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onDeleteClick(station);
                }
            });
        }
    }
}

