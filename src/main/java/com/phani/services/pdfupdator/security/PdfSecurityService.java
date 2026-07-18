package com.phani.services.pdfupdator.security;

import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;
import org.apache.pdfbox.pdmodel.encryption.StandardProtectionPolicy;
import org.springframework.stereotype.Service;



@Service
public class PdfSecurityService {


    private static final String OWNER_PASSWORD =
            "YourCompanyAdminPassword123";


    private static final String USER_PASSWORD =
            "";



    public void applySecurity(
            File inputFile,
            File outputFile) throws IOException {



        try (PDDocument document =
                     Loader.loadPDF(inputFile)) {



            AccessPermission permissions =
                    new AccessPermission();



            /*
             * Disable editing
             */
            permissions.setCanModify(false);



            /*
             * Disable copy/extract
             */
            permissions.setCanExtractContent(false);

            permissions.setCanExtractForAccessibility(false);



            /*
             * Disable annotations
             */
            permissions.setCanModifyAnnotations(false);



            /*
             * Disable form filling
             */
            permissions.setCanFillInForm(false);



            /*
             * Disable page manipulation
             */
            permissions.setCanAssembleDocument(false);



            /*
             * Allow printing
             */
            permissions.setCanPrint(true);



            StandardProtectionPolicy policy =
                    new StandardProtectionPolicy(
                            OWNER_PASSWORD,
                            USER_PASSWORD,
                            permissions
                    );



            /*
             * AES-256 encryption
             */
            policy.setEncryptionKeyLength(256);



            document.protect(policy);



            document.save(outputFile);

        }

    }

}