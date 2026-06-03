package com.jhansi.xml_processor.dto;

import java.util.List;

public class JobRequest {

    private List<String> urls;

    public JobRequest() {
    }

    public List<String> getUrls() {
        return urls;
    }

    public void setUrls(List<String> urls) {
        this.urls = urls;
    }
}