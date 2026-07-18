package com.phani.services.pdfupdator.metadata;

import java.io.File;
import java.io.IOException;


import org.apache.pdfbox.Loader;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.stereotype.Service;



@Service
public class FinalMetadataFixService {


    public void removeDates(
            File input,
            File output)
            throws IOException {



        try(PDDocument document =
                Loader.loadPDF(input)){



            document.getDocumentInformation()
                    .getCOSObject()
                    .removeItem(
                         COSName.CREATION_DATE
                    );


            document.getDocumentInformation()
                    .getCOSObject()
                    .removeItem(
                         COSName.MOD_DATE
                    );


            document.save(output);

        }

    }

}