package com.phani.services.pdfupdator;

import java.io.File;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.phani.services.pdfupdator.metadata.MetadataService;
import com.phani.services.pdfupdator.metadata.XmpCleanerService;
import com.phani.services.pdfupdator.metadata.FinalMetadataFixService;
import com.phani.services.pdfupdator.security.PdfSecurityService;



@Component
public class PdfProcessingRunner implements CommandLineRunner {


    private final MetadataService metadataService;

    private final XmpCleanerService xmpCleanerService;

    private final FinalMetadataFixService finalMetadataFixService;

    private final PdfSecurityService pdfSecurityService;



    public PdfProcessingRunner(
            MetadataService metadataService,
            XmpCleanerService xmpCleanerService,
            FinalMetadataFixService finalMetadataFixService,
            PdfSecurityService pdfSecurityService) {


        this.metadataService = metadataService;
        this.xmpCleanerService = xmpCleanerService;
        this.finalMetadataFixService = finalMetadataFixService;
        this.pdfSecurityService = pdfSecurityService;

    }




    @Override
    public void run(String... args)
            throws Exception {



        File input =
                new File(
                "input/sample.pdf"
                );



        File metadataCleaned =
                new File(
                "temp/01-metadata-cleaned.pdf"
                );


        File xmpCleaned =
                new File(
                "temp/02-xmp-cleaned.pdf"
                );


        File dateCleaned =
                new File(
                "temp/03-date-cleaned.pdf"
                );


        File finalOutput =
                new File(
                "output/final-customer.pdf"
                );



        System.out.println(
                "Step 1: Cleaning document metadata"
        );


        metadataService.updateMetadata(
                input,
                metadataCleaned
        );



        System.out.println(
                "Step 2: Removing XMP metadata"
        );


        xmpCleanerService.removeXmpMetadata(
                metadataCleaned,
                xmpCleaned
        );



        System.out.println(
                "Step 3: Removing Create/Modify dates"
        );


        finalMetadataFixService.removeDates(
                xmpCleaned,
                dateCleaned
        );



        System.out.println(
                "Step 4: Applying PDF security"
        );


        pdfSecurityService.applySecurity(
                dateCleaned,
                finalOutput
        );



        System.out.println(
                "PDF processing completed:"
        );

        System.out.println(
                finalOutput.getAbsolutePath()
        );

    }

}