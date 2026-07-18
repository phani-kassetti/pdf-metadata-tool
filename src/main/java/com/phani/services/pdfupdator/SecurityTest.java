package com.phani.services.pdfupdator;

import java.io.File;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.phani.services.pdfupdator.security.PdfSecurityService;



//@Component
public class SecurityTest implements CommandLineRunner {


    private final PdfSecurityService securityService;



    public SecurityTest(
            PdfSecurityService securityService) {

        this.securityService = securityService;

    }



    @Override
    public void run(String... args)
            throws Exception {



        File input =
                new File(
                "output/xmp-cleaned.pdf"
                );


        File output =
                new File(
                "output/final-secured.pdf"
                );



        securityService.applySecurity(
                input,
                output
        );


        System.out.println(
                "PDF security applied successfully"
        );

    }

}