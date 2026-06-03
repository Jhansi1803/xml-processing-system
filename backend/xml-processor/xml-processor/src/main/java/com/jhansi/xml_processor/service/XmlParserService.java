package com.jhansi.xml_processor.service;

import com.jhansi.xml_processor.entity.Record;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class XmlParserService {

    public List<Record> parse(String xmlContent, String sourceUrl) {

        List<Record> records = new ArrayList<>();

        Record record = new Record();

        record.setTitle("Sample Record");
        record.setLink(sourceUrl);
        record.setAuthor("Unknown");
        record.setSummary("Parsed from XML");
        record.setSourceUrl(sourceUrl);
        record.setPublishedDate(LocalDateTime.now());
        record.setCreatedAt(LocalDateTime.now());

        records.add(record);

        return records;
    }
}