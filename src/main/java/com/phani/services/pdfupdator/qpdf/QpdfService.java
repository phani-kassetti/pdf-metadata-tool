package com.phani.services.pdfupdator.qpdf;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

import org.springframework.stereotype.Service;



@Service
public class QpdfService {


    private final String qpdfPath =
            "qpdf";


    public void showPdfInfo(File pdf)
            throws Exception {


        ProcessBuilder builder =
                new ProcessBuilder(
                        qpdfPath,
                        "--show-object=trailer",
                        pdf.getAbsolutePath()
                );


        builder.redirectErrorStream(true);


        Process process =
                builder.start();



        BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(
                                process.getInputStream()
                        )
                );


        String line;


        while((line = reader.readLine()) != null){

            System.out.println(line);

        }


        process.waitFor();

    }

}