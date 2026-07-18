package com.phani.services.pdfupdator.metadata;

import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.springframework.stereotype.Service;


@Service
public class MetadataService {


    private static final String PRODUCER_NAME =
            "ADP, Employer Services using ABCpdf";


    /**
     * Cleans PDF metadata and sets custom producer
     *
     * @param inputFile  Original PDF
     * @param outputFile Processed PDF
     */
    public void updateMetadata(File inputFile, File outputFile)
            throws IOException {


        try (PDDocument document = Loader.loadPDF(inputFile)) {


            PDDocumentInformation info =
                    document.getDocumentInformation();


            // Remove existing metadata
            info.setAuthor("");
            info.setTitle("");
            info.setSubject("");
            info.setKeywords("");
            info.setCreator("");


            // Set your company producer
            info.setProducer(PRODUCER_NAME);


            /*
             * Save updated PDF
             */
            document.save(outputFile);

        }

    }
}