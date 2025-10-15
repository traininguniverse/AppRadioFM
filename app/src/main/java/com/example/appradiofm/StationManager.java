package com.example.appradiofm;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class StationManager {
    private static final String PREFS_NAME = "RadioStationsPrefs";
    private static final String STATIONS_KEY = "stations";
    private SharedPreferences preferences;
    private Gson gson;

    public StationManager(Context context) {
        preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveStations(List<RadioStation> stations) {
        String json = gson.toJson(stations);
        preferences.edit().putString(STATIONS_KEY, json).apply();
    }

    public List<RadioStation> loadStations() {
        String json = preferences.getString(STATIONS_KEY, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<List<RadioStation>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public void addStation(RadioStation station) {
        List<RadioStation> stations = loadStations();
        stations.add(station);
        saveStations(stations);
    }

    public void removeStation(long stationId) {
        List<RadioStation> stations = loadStations();
        stations.removeIf(station -> station.getId() == stationId);
        saveStations(stations);
    }
}

