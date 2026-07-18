package com.phani.services.pdfupdator;

import java.io.File;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.phani.services.pdfupdator.metadata.XmpCleanerService;



//@Component
public class XmpTest implements CommandLineRunner {


    private final XmpCleanerService xmpCleanerService;


    public XmpTest(
            XmpCleanerService xmpCleanerService) {

        this.xmpCleanerService = xmpCleanerService;

    }



    @Override
    public void run(String... args)
            throws Exception {


        File input =
                new File(
                "output/metadata-cleaned.pdf"
                );


        File output =
                new File(
                "output/xmp-cleaned.pdf"
                );



        xmpCleanerService.removeXmpMetadata(
                input,
                output
        );


        System.out.println(
                "XMP metadata removed successfully"
        );

    }
}