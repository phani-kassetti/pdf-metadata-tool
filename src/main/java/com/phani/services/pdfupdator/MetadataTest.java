package com.phani.services.pdfupdator;

import java.io.File;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.phani.services.pdfupdator.metadata.MetadataService;


//@Component
public class MetadataTest implements CommandLineRunner {


    private final MetadataService metadataService;


    public MetadataTest(
            MetadataService metadataService) {

        this.metadataService = metadataService;

    }



    @Override
    public void run(String... args)
            throws Exception {


        File input =
                new File("input/sample.pdf");


        File output =
                new File("output/metadata-cleaned.pdf");



        metadataService.updateMetadata(
                input,
                output
        );


        System.out.println(
                "Metadata update completed"
        );

    }
}