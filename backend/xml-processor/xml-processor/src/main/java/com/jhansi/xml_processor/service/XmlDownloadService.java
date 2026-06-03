package com.jhansi.xml_processor.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class XmlDownloadService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String downloadXml(String url) {

        try {
            return restTemplate.getForObject(
                    url,
                    String.class
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to download XML from : " + url,
                    e
            );
        }
    }
}