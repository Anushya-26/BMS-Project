package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.DocumentResponseDto;
import com.springboot.bank.model.Document;

public class DocumentResponseMapper {

    public static DocumentResponseDto mapEntityToDto(Document document) {

        return new DocumentResponseDto(

                document.getId(),

                document.getDocType(),

                document.getFilePath(),

                document.getUploadTime(),

                document.getStatus(),

                document.getLoanApplication().getId()

        );

    }

}