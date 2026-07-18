package com.phani.services.pdfupdator;

import java.io.File;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.phani.services.pdfupdator.qpdf.QpdfService;



//@Component
public class QpdfTest implements CommandLineRunner {


    private final QpdfService qpdfService;



    public QpdfTest(QpdfService qpdfService){

        this.qpdfService=qpdfService;

    }



    @Override
    public void run(String... args)
            throws Exception {


        File file =
          new File(
          "output/final-secured.pdf"
          );


        qpdfService.showPdfInfo(file);

    }

}