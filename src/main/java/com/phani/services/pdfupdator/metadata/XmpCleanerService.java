package com.phani.services.pdfupdator.metadata;

import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDMetadata;
import org.springframework.stereotype.Service;


@Service
public class XmpCleanerService {


    /**
     * Removes embedded XMP metadata
     *
     * @param inputFile  PDF input
     * @param outputFile PDF output
     */
    public void removeXmpMetadata(
            File inputFile,
            File outputFile) throws IOException {


        try (PDDocument document =
                     Loader.loadPDF(inputFile)) {


            /*
             * Remove XMP metadata stream
             */
            document.getDocumentCatalog()
                    .setMetadata(null);


            /*
             * Save cleaned PDF
             */
            document.save(outputFile);

        }

    }
}