package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.DocumentRegisterDto;
import com.springboot.bank.model.Document;

public class DocumentRegisterMapper {

    public static Document mapDtoToEntity(DocumentRegisterDto dto) {

        Document document = new Document();

        document.setDocType(dto.docType());
        document.setFilePath(dto.filePath());
        document.setStatus(dto.status());

        return document;
    }

}