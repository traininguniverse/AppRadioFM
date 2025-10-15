package com.example.appradiofm;

public class RadioStation {
    private String name;
    private String url;
    private long id;

    public RadioStation(String name, String url) {
        this.name = name;
        this.url = url;
        this.id = System.currentTimeMillis();
    }

    public RadioStation(String name, String url, long id) {
        this.name = name;
        this.url = url;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}

